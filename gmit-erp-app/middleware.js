import { NextResponse } from "next/server";
import { jwtDecode } from "jwt-decode";

export function middleware(request) {
  const token = request.cookies.get("access_token")?.value;

  // Not logged in
  if (!token) {
    return NextResponse.redirect(new URL("/auth/signin", request.url));
  }

  try {
    const payload = jwtDecode(token);

    console.log(payload)

    const role = payload.role;
    const path = request.nextUrl.pathname;

    // Admin routes
    if (path.startsWith("/admin") && role !== "ADMIN") {
      return NextResponse.redirect(
        new URL("/unauthorized", request.url)
      );
    }

    // User routes
    if (path.startsWith("/user") && role !== "USER") {
      return NextResponse.redirect(
        new URL("/unauthorized", request.url)
      );
    }

    return NextResponse.next();
  } catch (error) {
    return NextResponse.redirect(
      new URL("/auth/signin", request.url)
    );
  }
}

export const config = {
  matcher: [
    "/admin/:path*",
    "/user/:path*",
  ],
};




// import { NextResponse } from "next/server";
// import { jwtDecode } from "jwt-decode";

// export function middleware(request) {
//   const token = request.cookies.get("access_token")?.value;
//   const path = request.nextUrl.pathname;

//   const publicRoutes = [
//     "/",
//     "/auth/signin",
//     "/auth/signup",
//   ];

//   // No token
//   if (!token) {
//     // Allow public pages
//     if (publicRoutes.includes(path)) {
//       return NextResponse.next();
//     }

//     // Block protected pages
//     return NextResponse.redirect(
//       new URL("/auth/signin", request.url)
//     );
//   }

//   try {
//     const { role } = jwtDecode(token);

//     if (path.startsWith("/admin") && role !== "ADMIN") {
//       return NextResponse.redirect(
//         new URL("/unauthorized", request.url)
//       );
//     }

//     if (path.startsWith("/user") && role !== "USER") {
//       return NextResponse.redirect(
//         new URL("/unauthorized", request.url)
//       );
//     }

//     return NextResponse.next();
//   } catch {
//     return NextResponse.redirect(
//       new URL("/auth/signin", request.url)
//     );
//   }
// }