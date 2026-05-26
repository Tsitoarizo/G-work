<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>G-work Admin</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 flex">

    <!-- Sidebar -->
    <aside class="w-64 min-h-screen bg-slate-900 text-white flex flex-col">
        <div class="p-6">
            <h1 class="text-2xl font-bold text-blue-400">G-work</h1>
            <p class="text-xs text-slate-400">HR Management System</p>
        </div>

        <nav class="flex-1 px-4 space-y-2">
            <a href="#" class="flex items-center p-3 hover:bg-slate-800 rounded-lg transition">
                <span>Tableau de bord</span>
            </a>
            <a href="#" class="flex items-center p-3 hover:bg-slate-800 rounded-lg transition">
                <span>Employés</span>
            </a>
            <a href="#" class="flex items-center p-3 hover:bg-slate-800 rounded-lg transition">
                <span>Projets</span>
            </a>
            <a href="#" class="flex items-center p-3 hover:bg-slate-800 rounded-lg transition">
                <span>Pointages</span>
            </a>
        </nav>

        <div class="p-4 border-t border-slate-800">
            <form method="POST" action="#">
                <button type="submit" class="w-full text-left p-3 text-red-400 hover:bg-slate-800 rounded-lg transition">
                    Déconnexion
                </button>
            </form>
        </div>
    </aside>

    <!-- Main Content -->
    <main class="flex-1 p-8">
        <header class="flex justify-between items-center mb-8">
            <div>
                <h2 class="text-3xl font-bold text-slate-800">Bonjour, Marc</h2>
                <p class="text-slate-500">Gérez globalement vos collaborateurs.</p>
            </div>
            <div class="text-right">
                <div class="text-2xl font-mono text-slate-800" id="clock">08:54:02</div>
                <div class="text-slate-400">Mardi 20 Mai 2025</div>
            </div>
        </header>

        <section class="grid grid-cols-1 md:grid-cols-3 gap-6">
            <!-- Widgets/Cartes ici -->
            <div class="bg-white p-6 rounded-xl shadow-sm border border-gray-100">
                <h3 class="text-slate-400 text-sm uppercase font-bold">Employés</h3>
                <p class="text-3xl font-bold text-slate-800">142</p>
            </div>
        </section>
    </main>

    <script>
        function updateClock() {
            const now = new Date();
            const time = now.toLocaleTimeString('fr-FR');
            document.getElementById('clock').textContent = time;
        }
        setInterval(updateClock, 1000);
    </script>
</body>
</html>
