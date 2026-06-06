export const config = {
  apiUrl: process.env.NEXT_PUBLIC_API_URL || 'http://localhost:5000/api',
  isDevelopment: process.env.NODE_ENV === 'development',
  isProduction: process.env.NODE_ENV === 'production',
  appName: process.env.NEXT_PUBLIC_APP_NAME || 'ERPFlow',
  enableLogs:true
};