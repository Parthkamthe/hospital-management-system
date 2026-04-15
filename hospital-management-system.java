import { Toaster } from "@/components/ui/sonner";
import { TooltipProvider } from "@/components/ui/tooltip";
import NotFound from "@/pages/NotFound";
import { Route, Switch } from "wouter";
import ErrorBoundary from "./components/ErrorBoundary";
import { ThemeProvider } from "./contexts/ThemeContext";
import Dashboard from "./pages/Dashboard";
import PatientManagement from "./pages/PatientManagement";
import DoctorManagement from "./pages/DoctorManagement";
import AppointmentBooking from "./pages/AppointmentBooking";
import PatientDetail from "./pages/PatientDetail";


function Router() {
  return (
    <Switch>
      <Route path={"/"} component={Dashboard} />
      <Route path={"/patients"} component={PatientManagement} />
      <Route path={"/patients/:id"} component={PatientDetail} />
      <Route path={"/doctors"} component={DoctorManagement} />
      <Route path={"/appointments"} component={AppointmentBooking} />
      <Route path={"/404"} component={NotFound} />
      {/* Final fallback route */}
      <Route component={NotFound} />
    </Switch>
  );
}

function App() {
  return (
    <ErrorBoundary>
      <ThemeProvider
        defaultTheme="light"
      >
        <TooltipProvider>
          <Toaster />
          <Router />
        </TooltipProvider>
      </ThemeProvider>
    </ErrorBoundary>
  );
}

export default App; import { useState } from "react";
import { Link, useLocation } from "wouter";
import { Menu, X, Home, Users, Stethoscope, Calendar } from "lucide-react";

export default function Sidebar() {
  const [isOpen, setIsOpen] = useState(false);
  const [location] = useLocation();

  const navItems = [
    { label: "Dashboard", href: "/", icon: Home },
    { label: "Patients", href: "/patients", icon: Users },
    { label: "Doctors", href: "/doctors", icon: Stethoscope },
    { label: "Appointments", href: "/appointments", icon: Calendar },
  ];

  const isActive = (href: string) => location === href;

  return (
    <>
      <button
        onClick={() => setIsOpen(!isOpen)}
        className="fixed top-4 left-4 z-50 md:hidden p-2 bg-[#FF6B5B] text-white rounded-lg hover:bg-[#E85A4A] transition-colors"
      >
        {isOpen ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
      </button>

      <aside
        className={`fixed md:relative top-0 left-0 h-screen w-64 bg-[#FFFBF0] shadow-lg transform transition-transform duration-300 ease-in-out z-40 ${
          isOpen ? "translate-x-0" : "-translate-x-full md:translate-x-0"
        }`}
      >
        <div className="p-6 md:p-8">
          <Link href="/">
            <div className="flex items-center gap-3 mb-8 cursor-pointer hover:opacity-80 transition-opacity">
              <div className="w-12 h-12 bg-gradient-to-br from-[#FF6B5B] to-[#E85A4A] rounded-xl flex items-center justify-center">
                <span className="text-white [font-family:Playfair Display,serif] font-bold text-lg">KM</span>
              </div>
              <div>
                <h1 className="text-lg [font-family:Playfair Display,serif] font-bold text-[#3E2723]">KM Hospital</h1>
                <p className="text-xs text-[#8D6E63]">Management System</p>
              </div>
            </div>
          </Link>

          <nav className="space-y-2">
            {navItems.map((item) => {
              const Icon = item.icon;
              const active = isActive(item.href);
              return (
                <Link key={item.href} href={item.href}>
                  <a
                    onClick={() => setIsOpen(false)}
                    className={`flex items-center gap-3 px-4 py-3 rounded-xl transition-all duration-200 ${
                      active
                        ? "bg-[#FF6B5B] text-white shadow-md"
                        : "text-[#6D4C41] hover:bg-[#F5E6E0]"
                    }`}
                  >
                    <Icon className="w-5 h-5" />
                    <span className="[font-family:Lato,sans-serif] font-medium">{item.label}</span>
                  </a>
                </Link>
              );
            })}
          </nav>

          <div className="my-6 border-t border-[#E8D7D0]"></div>

          <div className="bg-gradient-to-br from-[#FFF0ED] to-[#FFFBF0] p-4 rounded-xl border border-[#FFD7CF]">
            <p className="text-xs [font-family:Playfair Display,serif] font-bold text-[#FF6B5B] mb-1">QUICK INFO</p>
            <p className="text-sm [font-family:Lato,sans-serif] text-[#6D4C41] leading-relaxed">
              Emergency Hotline:   

              <span className="font-bold text-[#3E2723]">+1 (555) 123-4567</span>
            </p>
          </div>
        </div>
      </aside>

      {isOpen && (
        <div
          className="fixed inset-0 bg-black/50 z-30 md:hidden"
          onClick={() => setIsOpen(false)}
        ></div>
      )}
    </>
  );
} @import "tailwindcss";
@import "tw-animate-css";

@custom-variant dark (&:is(.dark *));

@theme inline {
  --font-family-lato: 'Lato', sans-serif;
  --font-family-playfair: 'Playfair Display', serif;
  --radius-sm: calc(var(--radius) - 4px);
  --radius-md: calc(var(--radius) - 2px);
  --radius-lg: var(--radius);
  --radius-xl: calc(var(--radius) + 4px);
  /* ... color and semantic tokens ... */
}

:root {
  /* Warm Healthcare Compassion Palette */
  --primary: #FF6B5B;
  --primary-foreground: #FFFBF0;
  --secondary: #7CB342;
  --secondary-foreground: #FFFBF0;
  --background: oklch(0.99 0.001 0);
  --foreground: oklch(0.2 0.01 30);
  /* ... more tokens ... */
}

@layer base {
  body {
    @apply bg-background text-foreground;
    font-family: 'Lato', sans-serif;
  }
  h1, h2, h3, h4, h5, h6 {
    font-family: 'Playfair Display', serif;
    @apply font-bold;
  }
}

@layer components {
  .card-warm {
    @apply rounded-2xl bg-white shadow-md hover:shadow-lg transition-shadow duration-300;
  }

  .btn-warm-primary {
    @apply rounded-xl px-4 py-2 font-medium transition-all duration-200 bg-[#FF6B5B] text-white hover:bg-[#E85A4A] hover:scale-105;
    font-family: 'Lato', sans-serif;
  }

  .btn-warm-secondary {
    @apply rounded-xl px-4 py-2 font-medium transition-all duration-200 bg-[#7CB342] text-white hover:bg-[#6BA032];
    font-family: 'Lato', sans-serif;
  }

  .btn-warm-outline {
    @apply rounded-xl px-4 py-2 font-medium transition-all duration-200 border-2 border-[#FF6B5B] text-[#FF6B5B] hover:bg-[#FFFBF0];
    font-family: 'Lato', sans-serif;
  }

  .status-pending {
    @apply inline-block px-3 py-1 rounded-full text-sm font-medium bg-yellow-100 text-yellow-800;
  }

  .status-confirmed {
    @apply inline-block px-3 py-1 rounded-full text-sm font-medium bg-green-100 text-green-800;
  }

  .status-completed {
    @apply inline-block px-3 py-1 rounded-full text-sm font-medium bg-blue-100 text-blue-800;
  }

  .status-cancelled {
    @apply inline-block px-3 py-1 rounded-full text-sm font-medium bg-red-100 text-red-800;
  }
}
