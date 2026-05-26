<?php

namespace Database\Seeders;

use App\Models\User;
use App\Models\Department;
use App\Models\Employee;
use App\Models\Project;
use App\Models\Task;
use App\Models\Attendance;
// use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;
use Illuminate\Support\Facades\Hash;

class DatabaseSeeder extends Seeder
{
    public function run(): void
    {
        // Créer les départements
        $it = Department::create(['name' => 'IT']);
        $hr = Department::create(['name' => 'RH']);
        $finance = Department::create(['name' => 'Finance']);

        // Créer l'admin
        $adminUser = User::create([
            'name' => 'Admin Gwork',
            'email' => 'admin@gwork.com',
            'password' => Hash::make('password'),
        ]);

        // Créer 15 employés
        for ($i = 1; $i <= 15; $i++) {
            $user = User::create([
                'name' => "Employé $i",
                'email' => "employee$i@gwork.com",
                'password' => Hash::make('password'),
            ]);

            $employee = Employee::create([
                'user_id' => $user->id,
                'department_id' => [1, 2, 3][array_rand([1, 2, 3])],
                'matricule' => "GW-100$i",
                'position' => 'Staff',
                'salary' => rand(3000, 5000),
                'hire_date' => now()->subYears(1),
            ]);

            // Historique de pointage pour chaque employé
            for ($j = 0; $j < 5; $j++) {
                Attendance::create([
                    'employee_id' => $employee->id,
                    'date' => now()->subDays($j),
                    'check_in' => '08:00:00',
                    'status' => 'present',
                ]);
            }
        }

        // Créer 2 projets
        $project1 = Project::create(['name' => 'App Mobile Gwork', 'description' => 'Développement de l\'app Android']);
        $project2 = Project::create(['name' => 'Refonte Web', 'description' => 'Nouveau design Laravel']);

        // Créer 10 tâches
        for ($k = 1; $k <= 5; $k++) {
            Task::create(['project_id' => $project1->id, 'title' => "Tâche App $k", 'status' => 'todo']);
            Task::create(['project_id' => $project2->id, 'title' => "Tâche Web $k", 'status' => 'todo']);
        }
    }
}
