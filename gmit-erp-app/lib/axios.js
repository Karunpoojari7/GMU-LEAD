import axios from "axios";
import { config } from "../config";

const apiClient = axios.create({
  baseURL: config.apiUrl,
  timeout: 30000,
  withCredentials: true,
  headers: {
    "Content-Type": "application/json",
  },
});

const refreshClient = axios.create({
  baseURL: config.apiUrl,
  timeout: 30000,
  withCredentials: true,
});

let isRefreshing = false;
let failedQueue = [];

const processQueue = (error = null) => {
  failedQueue.forEach((promise) => {
    if (error) {
      promise.reject(error);
    } else {
      promise.resolve();
    }
  });

  failedQueue = [];
};

// Request Interceptor
apiClient.interceptors.request.use(
  (requestConfig) => {
    requestConfig.metadata = {
      startTime: Date.now(),
    };

    requestConfig.headers["X-Request-ID"] =
      `${Date.now()}-${Math.random().toString(36).slice(2, 11)}`;

    return requestConfig;
  },
  Promise.reject
);

// Response Interceptor
apiClient.interceptors.response.use(
  (response) => {
    if (config.enableLogs) {
      const duration =
        Date.now() - response.config.metadata?.startTime;

      console.log(
        `[API] ${response.config.method?.toUpperCase()} ${
          response.config.url
        } (${duration}ms)`
      );
    }

    return response;
  },

  async (error) => {
    const originalRequest = error.config;

    if (!error.response) {
      return Promise.reject(error);
    }

    const isRefreshRequest =
      originalRequest.url?.includes("/auth/refresh");

    if (
      error.response.status === 401 &&
      !originalRequest._retry &&
      !isRefreshRequest
    ) {
      originalRequest._retry = true;

      // If refresh already running
      if (isRefreshing) {
        return new Promise((resolve, reject) => {
          failedQueue.push({
            resolve: () => resolve(apiClient(originalRequest)),
            reject,
          });
        });
      }

      isRefreshing = true;

      try {
        await refreshClient.post("/auth/refresh");

        processQueue();

        return apiClient(originalRequest);
      } catch (refreshError) {
        processQueue(refreshError);

        if (typeof window !== "undefined") {
          localStorage.clear();
          sessionStorage.clear();

          window.location.replace("/auth/signin");
        }

        return Promise.reject(refreshError);
      } finally {
        isRefreshing = false;
      }
    }

    if (config.enableLogs) {
      console.error("[API ERROR]", {
        method: originalRequest?.method,
        url: originalRequest?.url,
        status: error.response?.status,
        message: error.response?.data?.message,
      });
    }

    return Promise.reject(error);
  }
);

export default apiClient;