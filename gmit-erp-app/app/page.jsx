import {
  Package,
  Users,
  TrendingUp,
  Zap,
  ArrowRight,
  Building2,
  Calculator,
  Truck,
  Headphones,
  Shield,
  Cloud
} from "lucide-react";
import { IMAGES } from "../constants/Images";
import Image from "next/image";

export default function Home() {
  return (
    <div className="flex flex-col min-h-screen bg-white">
      {/* Navigation */}
      <nav className="fixed top-0 w-full bg-white/95 backdrop-blur-sm z-50 border-b border-orange-100">
        <div className="max-w-7xl mx-auto px-6 py-4 flex items-center justify-between">
          <div className="flex items-center gap-2">
            <Image src={IMAGES.LOGO} className="w-14 h-14 rounded-full" alt="GM University"/>
            <span className="font-bold text-xl text-gray-900">ERPFlow</span>
          </div>
          <div className="hidden md:flex items-center gap-8">
            <a href="#" className="text-sm font-medium text-gray-600 hover:text-orange-500 transition">Features</a>
            <a href="#" className="text-sm font-medium text-gray-600 hover:text-orange-500 transition">Modules</a>
            <a href="#" className="text-sm font-medium text-gray-600 hover:text-orange-500 transition">Pricing</a>
            <a href="#" className="text-sm font-medium text-gray-600 hover:text-orange-500 transition">Resources</a>
          </div>
          <div className="flex items-center gap-4">
            <button className="hidden sm:block text-sm font-medium text-gray-600 hover:text-orange-500 transition">Sign In</button>
            <button className="px-5 py-2 text-sm font-medium text-white bg-orange-500 hover:bg-orange-600 rounded-full transition shadow-lg shadow-orange-500/25">
              Start Free Trial
            </button>
          </div>
        </div>
      </nav>

      <main className="flex-1">
        {/* Hero Section */}
        <section className="pt-36 pb-20 px-6 relative overflow-hidden">
          <div className="absolute top-0 right-0 w-[600px] h-[600px] bg-orange-500/10 rounded-full blur-3xl -z-10" />
          <div className="absolute bottom-0 left-0 w-[600px] h-[600px] bg-orange-500/5 rounded-full blur-3xl -z-10" />
          <div className="max-w-6xl mx-auto text-center">
            <div className="inline-flex items-center gap-2 px-4 py-2 rounded-full bg-orange-50 border border-orange-200 mb-6">
              <Zap className="w-4 h-4 text-orange-500" />
              <span className="text-sm font-semibold text-orange-600">Complete ERP Solution</span>
            </div>
            <h1 className="text-6xl md:text-7xl font-extrabold tracking-tight text-gray-900 mb-6 leading-tight">
              Transform Your{" "}
              <span className="bg-gradient-to-r from-orange-500 to-orange-600 bg-clip-text text-transparent">
                Business Operations
              </span>
            </h1>
            <p className="text-xl text-gray-500 max-w-2xl mx-auto mb-10 font-medium">
              All-in-one ERP platform to manage inventory, finances, HR, and supply chain. Scale your business with confidence.
            </p>
            <div className="flex flex-col sm:flex-row items-center justify-center gap-4">
              <button className="px-8 py-3 bg-orange-500 hover:bg-orange-600 text-white font-bold rounded-full transition shadow-xl shadow-orange-500/30 flex items-center gap-2">
                Get Started Now <ArrowRight className="w-4 h-4" />
              </button>
              <button className="px-8 py-3 border-2 border-gray-200 text-gray-700 font-bold rounded-full hover:bg-gray-50 transition">
                Request Demo
              </button>
            </div>
            <div className="mt-12 flex flex-wrap items-center justify-center gap-6 text-sm font-medium text-gray-400">
              <span className="flex items-center gap-1">✓ No credit card</span>
              <span className="flex items-center gap-1">✓ 30-day free trial</span>
              <span className="flex items-center gap-1">✓ Cancel anytime</span>
              <span className="flex items-center gap-1">✓ 24/7 support</span>
            </div>
          </div>
        </section>

        {/* Stats Section */}
        <section className="py-16 bg-gradient-to-r from-orange-50 to-transparent border-y border-orange-100">
          <div className="max-w-7xl mx-auto px-6">
            <div className="grid grid-cols-2 md:grid-cols-4 gap-8 text-center">
              {[
                { number: "10k+", label: "Businesses" },
                { number: "99.9%", label: "Uptime" },
                { number: "5x", label: "Faster Operations" },
                { number: "50+", label: "Countries" },
              ].map((stat, i) => (
                <div key={i}>
                  <div className="text-4xl font-black text-orange-500">{stat.number}</div>
                  <div className="text-sm font-semibold text-gray-500 mt-1">{stat.label}</div>
                </div>
              ))}
            </div>
          </div>
        </section>

        {/* ERP Modules Section */}
        <section className="py-24 px-6">
          <div className="max-w-7xl mx-auto">
            <div className="text-center mb-16">
              <h2 className="text-4xl md:text-5xl font-extrabold text-gray-900 mb-4">
                Complete ERP Modules
              </h2>
              <p className="text-lg text-gray-500 max-w-2xl mx-auto font-medium">
                Everything you need to run your business efficiently in one powerful platform.
              </p>
            </div>
            <div className="grid md:grid-cols-3 gap-6">
              {[
                {
                  icon: <Package className="w-8 h-8 text-orange-500" strokeWidth={1.5} />,
                  title: "Inventory Management",
                  description: "Real-time tracking, automated reordering, and multi-warehouse support.",
                },
                {
                  icon: <Calculator className="w-8 h-8 text-orange-500" strokeWidth={1.5} />,
                  title: "Financial Management",
                  description: "Accounting, invoicing, expenses, and financial reporting.",
                },
                {
                  icon: <Users className="w-8 h-8 text-orange-500" strokeWidth={1.5} />,
                  title: "HR & Payroll",
                  description: "Employee management, attendance, payroll, and performance tracking.",
                },
                {
                  icon: <Truck className="w-8 h-8 text-orange-500" strokeWidth={1.5} />,
                  title: "Supply Chain",
                  description: "Procurement, vendor management, and purchase orders.",
                },
                {
                  icon: <Building2 className="w-8 h-8 text-orange-500" strokeWidth={1.5} />,
                  title: "CRM & Sales",
                  description: "Lead tracking, sales pipeline, and customer management.",
                },
                {
                  icon: <TrendingUp className="w-8 h-8 text-orange-500" strokeWidth={1.5} />,
                  title: "Analytics & Reports",
                  description: "Real-time dashboards and customizable reports.",
                },
              ].map((feature, i) => (
                <div key={i} className="group p-8 rounded-2xl bg-gray-50 border border-gray-100 hover:border-orange-200 hover:shadow-xl transition-all duration-300">
                  <div className="mb-4 p-3 bg-orange-100 rounded-xl w-fit group-hover:scale-110 transition-transform">
                    {feature.icon}
                  </div>
                  <h3 className="text-xl font-bold text-gray-900 mb-2">{feature.title}</h3>
                  <p className="text-gray-500 font-medium">{feature.description}</p>
                </div>
              ))}
            </div>
          </div>
        </section>

        {/* Benefits Section */}
        <section className="py-20 px-6 bg-orange-50/30">
          <div className="max-w-7xl mx-auto">
            <div className="grid md:grid-cols-2 gap-12 items-center">
              <div>
                <h2 className="text-4xl font-extrabold text-gray-900 mb-6">
                  Why choose ERPFlow?
                </h2>
                <div className="space-y-4">
                  {[
                    "Integrate all business processes in one platform",
                    "Real-time data analytics and insights",
                    "Scalable for businesses of all sizes",
                    "Secure cloud infrastructure",
                    "24/7 dedicated support team",
                  ].map((benefit, i) => (
                    <div key={i} className="flex items-center gap-3">
                      <div className="w-6 h-6 bg-orange-500 rounded-full flex items-center justify-center">
                        <Check className="w-4 h-4 text-white" />
                      </div>
                      <span className="text-gray-700 font-medium">{benefit}</span>
                    </div>
                  ))}
                </div>
              </div>
              <div className="grid grid-cols-2 gap-4">
                {[
                  { icon: <Shield className="w-12 h-12" />, label: "Enterprise Security", color: "from-blue-500 to-blue-600" },
                  { icon: <Cloud className="w-12 h-12" />, label: "Cloud Native", color: "from-purple-500 to-purple-600" },
                  { icon: <TrendingUp className="w-12 h-12" />, label: "Scalable", color: "from-green-500 to-green-600" },
                  { icon: <Headphones className="w-12 h-12" />, label: "24/7 Support", color: "from-pink-500 to-pink-600" },
                ].map((item, i) => (
                  <div key={i} className={`p-6 rounded-2xl bg-gradient-to-br ${item.color} text-white text-center`}>
                    <div className="flex justify-center mb-3">{item.icon}</div>
                    <p className="font-bold">{item.label}</p>
                  </div>
                ))}
              </div>
            </div>
          </div>
        </section>

        {/* CTA Section */}
        <section className="py-24 px-6">
          <div className="max-w-5xl mx-auto bg-gradient-to-br from-orange-500 to-orange-600 rounded-3xl p-16 text-center relative overflow-hidden">
            <div className="absolute top-0 right-0 w-80 h-80 bg-white/10 rounded-full blur-3xl" />
            <div className="absolute bottom-0 left-0 w-80 h-80 bg-black/10 rounded-full blur-3xl" />
            <div className="relative z-10">
              <h2 className="text-4xl md:text-5xl font-extrabold text-white mb-4">
                Ready to Transform Your Business?
              </h2>
              <p className="text-orange-100 text-lg mb-8 max-w-md mx-auto font-medium">
                Join thousands of businesses using ERPFlow to streamline operations.
              </p>
              <button className="px-10 py-4 bg-white text-orange-600 font-bold rounded-full hover:shadow-xl transition transform hover:scale-105">
                Start Free Trial →
              </button>
              <p className="text-orange-100 text-sm mt-6">No commitment • Cancel anytime</p>
            </div>
          </div>
        </section>
      </main>

      {/* Footer */}
      <footer className="border-t border-gray-200 py-12 px-6 bg-gray-50">
        <div className="max-w-7xl mx-auto">
          <div className="grid md:grid-cols-4 gap-8 mb-8">
            <div>
              <div className="flex items-center gap-2 mb-4">
                <div className="w-8 h-8 bg-gradient-to-br from-orange-500 to-orange-600 rounded-lg flex items-center justify-center">
                  <span className="text-white font-bold text-sm">ERP</span>
                </div>
                <span className="font-bold text-xl text-gray-900">ERPFlow</span>
              </div>
              <p className="text-sm text-gray-500">Complete ERP solution for modern businesses.</p>
            </div>
            <div>
              <h4 className="font-bold text-gray-900 mb-3">Product</h4>
              <ul className="space-y-2 text-sm text-gray-500">
                <li><a href="#" className="hover:text-orange-500">Features</a></li>
                <li><a href="#" className="hover:text-orange-500">Modules</a></li>
                <li><a href="#" className="hover:text-orange-500">Pricing</a></li>
              </ul>
            </div>
            <div>
              <h4 className="font-bold text-gray-900 mb-3">Company</h4>
              <ul className="space-y-2 text-sm text-gray-500">
                <li><a href="#" className="hover:text-orange-500">About Us</a></li>
                <li><a href="#" className="hover:text-orange-500">Blog</a></li>
                <li><a href="#" className="hover:text-orange-500">Careers</a></li>
              </ul>
            </div>
            <div>
              <h4 className="font-bold text-gray-900 mb-3">Legal</h4>
              <ul className="space-y-2 text-sm text-gray-500">
                <li><a href="#" className="hover:text-orange-500">Privacy</a></li>
                <li><a href="#" className="hover:text-orange-500">Terms</a></li>
                <li><a href="#" className="hover:text-orange-500">Security</a></li>
              </ul>
            </div>
          </div>
          <div className="border-t border-gray-200 pt-8 text-center text-sm text-gray-400">
            © 2024 ERPFlow. All rights reserved.
          </div>
        </div>
      </footer>
    </div>
  );
}

// Add Check icon component
function Check(props) {
  return (
    <svg
      {...props}
      xmlns="http://www.w3.org/2000/svg"
      width="24"
      height="24"
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
      strokeLinecap="round"
      strokeLinejoin="round"
    >
      <polyline points="20 6 9 17 4 12" />
    </svg>
  );
}