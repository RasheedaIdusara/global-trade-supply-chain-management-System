<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GlobalTrade Logistics - Enterprise Portal Login</title>
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
    <!-- FontAwesome Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <!-- Custom Notification CSS -->
    <link rel="stylesheet" href="css/notification.css">
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        brand: {
                            50: '#f0f7ff',
                            100: '#e0effe',
                            500: '#0284c7',
                            600: '#0284c7',
                            700: '#0369a1',
                            800: '#075985',
                            900: '#0c4a6e',
                        }
                    }
                }
            }
        }
    </script>
</head>
<body class="bg-slate-100 text-slate-800 min-h-screen flex items-center justify-center p-4 antialiased selection:bg-brand-500 selection:text-white">

<!-- Subtle Decorative Background Elements -->
<div class="fixed inset-0 overflow-hidden pointer-events-none">
    <div class="absolute -top-40 -right-40 w-96 h-96 bg-brand-200/50 rounded-full blur-3xl"></div>
    <div class="absolute -bottom-40 -left-40 w-96 h-96 bg-indigo-200/50 rounded-full blur-3xl"></div>
</div>

<!-- Main Card Container -->
<div class="relative w-full max-w-5xl bg-white/90 backdrop-blur-md rounded-2xl border border-slate-200/80 shadow-2xl overflow-hidden grid grid-cols-1 lg:grid-cols-12">

    <!-- Left Branding Panel (Hidden on small screens) -->
    <div class="hidden lg:flex lg:col-span-5 bg-gradient-to-br from-slate-50 via-brand-50/50 to-indigo-50/50 p-10 flex-col justify-between border-r border-slate-200/80 relative">
        <div>
            <!-- Company Logo -->
            <div class="flex items-center gap-3">
                <div class="w-10 h-10 rounded-xl bg-gradient-to-tr from-brand-600 to-blue-600 flex items-center justify-center text-white font-bold text-xl shadow-lg shadow-brand-500/20">
                    <i class="fa-solid fa-boxes-packing"></i>
                </div>
                <div>
                    <h1 class="font-extrabold tracking-wider text-lg text-slate-900">GLOBALTRADE</h1>
                </div>
            </div>

            <div class="mt-16 space-y-6">
                <h2 class="text-3xl font-bold leading-tight text-slate-900">
                    Global Supply Chain Management System
                </h2>
                <p class="text-slate-600 text-sm leading-relaxed">
                    Secure Enterprise Access for Shipment Tracking, Customs Clearance, Vendor Monitoring, and Real-time Fleet Management.
                </p>
            </div>
        </div>

        <!-- Features Badge -->
        <div class="space-y-3 border-t border-slate-200 pt-6">
            <div class="flex items-center gap-3 text-xs text-slate-600 font-medium">
                <div class="w-6 h-6 rounded-full bg-emerald-100 text-emerald-600 flex items-center justify-center text-xs">
                    <i class="fa-solid fa-shield-halved"></i>
                </div>
                <span>JAAS Authenticated Security System</span>
            </div>
            <div class="flex items-center gap-3 text-xs text-slate-600 font-medium">
                <div class="w-6 h-6 rounded-full bg-brand-100 text-brand-600 flex items-center justify-center text-xs">
                    <i class="fa-solid fa-clock"></i>
                </div>
                <span>Real-time EJB Timer Monitoring</span>
            </div>
        </div>
    </div>

    <!-- Right Login Form Panel -->
    <div class="lg:col-span-7 p-8 sm:p-12 flex flex-col justify-center bg-white">

        <div class="mb-8">
            <h2 class="text-2xl font-bold text-slate-900 tracking-tight">Sign In to Account</h2>
            <p class="text-slate-500 text-sm mt-1">Type your username or email and enter system.</p>
        </div>

        <form id="loginForm" action="login" method="POST" class="space-y-5">

            <!-- Username/Email Field -->
            <div>
                <label for="username" class="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-2">
                    Username or Email
                </label>
                <div class="relative">
                    <input type="text" id="username" name="username" placeholder="e.g. john.doe@globaltrade.com" required
                           class="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-3 pl-11 text-sm text-slate-800 placeholder-slate-400 focus:bg-white focus:outline-none focus:border-brand-600 focus:ring-2 focus:ring-brand-500/20 transition-all">
                    <i class="fa-solid fa-envelope absolute left-4 top-3.5 text-slate-400 text-sm"></i>
                </div>
            </div>

            <!-- Password Field -->
            <div>
                <div class="flex justify-between items-center mb-2">
                    <label for="password" class="block text-xs font-bold uppercase tracking-wider text-slate-700">
                        Password
                    </label>
                    <a href="#" class="text-xs font-semibold text-brand-600 hover:text-brand-700 transition-colors">Forgot Password?</a>
                </div>
                <div class="relative">
                    <input type="password" id="password" name="password" placeholder="••••••••••••" required
                           class="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-3 pl-11 text-sm text-slate-800 placeholder-slate-400 focus:bg-white focus:outline-none focus:border-brand-600 focus:ring-2 focus:ring-brand-500/20 transition-all">
                    <i class="fa-solid fa-lock absolute left-4 top-3.5 text-slate-400 text-sm"></i>
                </div>
            </div>

            <!-- Remember Me & Security Notice -->
            <div class="flex items-center justify-between text-xs pt-1">
                <label class="flex items-center gap-2 text-slate-600 font-medium cursor-pointer">
                    <input type="checkbox" class="w-4 h-4 rounded bg-slate-100 border-slate-300 text-brand-600 focus:ring-brand-500/20">
                    <span>Remember session</span>
                </label>
            </div>

            <!-- Submit Button -->
            <button type="submit"
                    class="w-full mt-2 bg-gradient-to-r from-brand-600 to-blue-600 hover:from-brand-700 hover:to-blue-700 text-white font-semibold py-3 rounded-xl shadow-lg shadow-brand-600/20 focus:outline-none focus:ring-2 focus:ring-brand-500/50 active:scale-[0.99] transition-all flex items-center justify-center gap-2">
                <span>Authenticate & Access</span>
                <i class="fa-solid fa-arrow-right text-xs"></i>
            </button>
        </form>

        <!-- Audit Trail Notice (Matches PDF requirements) -->
        <p class="mt-8 text-center text-xs text-slate-400">
            <i class="fa-solid fa-circle-info mr-1 text-slate-400"></i> Unauthorized access attempts are strictly logged in audit trail[cite: 1].
        </p>
    </div>
</div>

<!-- Custom Notification JS Script -->
<script src="js/notification.js"></script>

<script>
    // Initialize Notification System
    const notif = typeof Notification === 'function' ? Notification({
        position: 'top-right',
        duration: 4000,
        maxOpened: 3
    }) : null;

    // Login Form Validation & Notification Example
    document.getElementById('loginForm').addEventListener('submit', function (e) {
        // Frontend validation / Testing logic
        const username = document.getElementById('username').value;
        const password = document.getElementById('password').value;
        const role = document.getElementById('user_role').value;

        if (!username || !password) {
            e.preventDefault();
            if (notif) {
                notif.error({
                    title: 'Authentication Error',
                    message: 'Please fill in both Username and Password fields.'
                });
            }
        } else {
            // If demoing frontend notification on success:
            // e.preventDefault();
            // notif.success({
            //     title: 'Success',
            //     message: `Logging in as ${role}...`
            // });
        }
    });
</script>
</body>
</html>

