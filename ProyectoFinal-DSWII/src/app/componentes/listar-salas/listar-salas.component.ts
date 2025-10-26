import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Sala } from '../../models/sala';
import { SalaService } from '../../services/sala.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-listar-salas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './listar-salas.component.html',
  styleUrls: ['./listar-salas.component.css']
})
export class ListarSalasComponent {
  salas: Sala[] = [];
  salasOriginales: Sala[] = [];
  capacidadSeleccionada: number = 0;

  constructor(private salaService: SalaService, private router: Router) {}

  ngOnInit(): void {
    this.cargarSalas();
  }

  cargarSalas(): void {
    this.salaService.getAllSalas().subscribe({
      next: (data) => {
        this.salas = data;
        this.salasOriginales = data;
        console.log('Salas cargadas:', this.salas);
      },
      error: (err) => console.error('Error al obtener salas:', err)
    });
  }

  irAregistrarSala(): void {
    this.router.navigate(['/registroSala']);
  }

  irAactualizarSala(id: number): void {
    this.router.navigate(['/actualizarSala', id]);
  }

  eliminarSala(id: number): void {
    if (confirm('¿Estás seguro de que deseas eliminar esta sala?')) {
      this.salaService.eliminarSala(id).subscribe({
        next: () => this.cargarSalas(),
        error: (err) => console.error('Error al eliminar la sala:', err)
      });
    }
  }

  filtrarSalas(): void {
    if (this.capacidadSeleccionada > 0) {
      this.salas = this.salasOriginales.filter(
        sala => sala.capacidad <= this.capacidadSeleccionada
      );
    } else {
      this.salas = [...this.salasOriginales];
    }
  }

  limpiarFiltros(): void {
    this.capacidadSeleccionada = 0;
    this.salas = [...this.salasOriginales];
  }
}
