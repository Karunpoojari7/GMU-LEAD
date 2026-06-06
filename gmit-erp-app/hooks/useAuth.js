// hooks/useAuth.js
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { useRouter } from 'next/navigation';
import toast from 'react-hot-toast';
import authService from '../services/authService';

// Role-based dashboard paths
const DASHBOARD_ROUTES = {
  ADMIN: '/admin/dashboard'
};

export const useLogin = () => {
  const queryClient = useQueryClient();
  const router = useRouter();
  
  return useMutation({
    mutationKey:["user"],
    mutationFn: ({ email, password, rememberMe }) => 
      authService.login(email, password, rememberMe),
    onSuccess: async (data, variables) => {
      // Show loading toast
      const loadingToast = toast.loading('Fetching your dashboard...');
      
      try {
        // After login, fetch user data to get role
        const userData = await authService.getCurrentUser();

        // Store user data
        const storage = variables.rememberMe ? localStorage : sessionStorage;
        storage.setItem('user', JSON.stringify(userData.data));
        storage.setItem('isAuthenticated', 'true');
        storage.setItem('role', userData.data.role);
        
        
        // Dismiss loading toast
        toast.dismiss(loadingToast);
        
        // Show success message
        toast.success(`Welcome back, ${userData.data.name || "User"}!`, {
          duration: 3000,
        });
        
        // Navigate based on role
        const dashboardPath = DASHBOARD_ROUTES[userData.data.role] || DASHBOARD_ROUTES.user;
        router.push(dashboardPath);
      } catch (error) {
        toast.dismiss(loadingToast);
        const errorMessage = authService.getErrorMessage(error);
        console.log(error)
        toast.error(errorMessage);
        router.push('/auth/signin');
      }
    },
    onError: (error) => {
      const errorMessage = authService.getErrorMessage(error);
      toast.error(errorMessage)
    },
  });
};

export const useLogout = () => {
  const queryClient = useQueryClient();
  const router = useRouter();
  
  return useMutation({
    mutationFn: () => authService.logout(),
    onSuccess: () => {
      queryClient.clear();
      toast.success('Logged out successfully', {
        duration: 2000,
      });
      setTimeout(() => {
        router.push('/auth/signin');
      }, 1000);
    },
    onError: (error) => {
      toast.error('Logout failed. Please try again.');
      queryClient.clear();
      setTimeout(() => {
        router.push('/auth/signin');
      }, 1000);
    },
  });
};

export const useCurrentUser = () => {
  return useQuery({
    queryKey: ['user'],
    queryFn: () => authService.getCurrentUser(),
    staleTime: 5 * 60 * 1000,
    retry: 1,
    onError: (error) => {
      console.error('Failed to fetch user:', error);
    },
  });
};