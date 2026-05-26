<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Attendance;
use Illuminate\Http\Request;

class AttendanceController extends Controller
{
    public function index()
    {
        // Retourne les pointages de l'utilisateur connecté s'il est un employé
        $user = auth()->user();
        if ($user->employee) {
            return response()->json(Attendance::where('employee_id', $user->employee->id)->get());
        }
        return response()->json(Attendance::all());
    }

    public function store(Request $request)
    {
        $validated = $request->validate([
            'employee_id' => 'required|exists:employees,id',
            'date' => 'required|date',
            'check_in' => 'nullable',
            'check_out' => 'nullable',
            'status' => 'required|in:present,absent,late,on_leave',
        ]);

        $attendance = Attendance::create($validated);
        return response()->json($attendance, 201);
    }
}
