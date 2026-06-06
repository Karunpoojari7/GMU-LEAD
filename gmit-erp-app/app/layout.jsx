import { Geist, Geist_Mono } from "next/font/google";
import { Outfit } from "next/font/google";
import "./globals.css";
import QueryProvider from "./providers/QueryProvider"
import { Toaster } from "react-hot-toast";

const geistSans = Geist({
  variable: "--font-geist-sans",
  subsets: ["latin"],
});

const geistMono = Geist_Mono({
  variable: "--font-geist-mono",
  subsets: ["latin"],
});

const outfit = Outfit({
  variable: "--font-outfit",
  subsets: ["latin"],
  weight: ["400", "500", "600", "700", "800", "900"],
  display: "swap",
});

export const metadata = {
  title: "ERPFlow - Enterprise Resource Planning",
  description: "Complete ERP solution for modern businesses. Manage inventory, finance, HR, and operations in one platform.",
};

export default function RootLayout({
  children,
}) {
  return (
    <html
      lang="en"
      className={`${geistSans.variable} ${geistMono.variable} ${outfit.variable} h-full antialiased`}
    >
      <body className="min-h-full w-full font-outfit">
        <QueryProvider>
          {children}
          <Toaster containerClassName="text-[0.8rem]" position="top-right"/>
        </QueryProvider>
      </body>
    </html>
  );
}