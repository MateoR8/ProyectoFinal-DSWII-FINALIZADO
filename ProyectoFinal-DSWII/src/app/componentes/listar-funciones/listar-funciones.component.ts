import { Component, OnInit } from '@angular/core';
import { Funcion } from '../../models/funcion';
import { FuncionService } from '../../services/funcion.service';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-listar-funciones',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './listar-funciones.component.html',
  styleUrl: './listar-funciones.component.css'
})
export class ListarFuncionesComponent implements OnInit {
  funciones: Funcion[] = [];
  funcionesOriginales: Funcion[] = [];
  fechaSeleccionada: string = '';

  constructor(private funcionService: FuncionService, private router: Router) {}

  ngOnInit(): void {
    this.cargarFunciones();
  }

  cargarFunciones(): void {
    this.funcionService.getAllFunciones().subscribe(data => {
      this.funciones = data;
      this.funcionesOriginales = data;
    });
  }

  irAregistrarFuncion(): void {
    this.router.navigate(['/registroFuncion']);
  }

  irAactualizarFuncion(id: number): void {
    this.router.navigate(['/actualizarFuncion', id]);
  }

  eliminarFuncion(id: number): void {
    if (confirm('¿Estás seguro de que deseas eliminar esta función?')) {
      this.funcionService.eliminarFuncion(id).subscribe({
        next: msg => {
          console.log(msg);
          this.cargarFunciones();
        },
        error: err => console.error('Error al eliminar la función:', err)
      });
    }
  }

  filtrarFuncion(): void {
    if (this.fechaSeleccionada) {
      this.funciones = this.funcionesOriginales.filter(f =>
        f.fechafuncion.startsWith(this.fechaSeleccionada)
      );
    } else {
      this.funciones = [...this.funcionesOriginales];
    }
  }

  limpiarFiltros(): void {
    this.fechaSeleccionada = '';
    this.funciones = [...this.funcionesOriginales];
  }
}
