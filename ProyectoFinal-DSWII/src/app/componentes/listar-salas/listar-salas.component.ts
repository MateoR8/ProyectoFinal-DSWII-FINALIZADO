import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Sala } from '../../models/sala';
import { SalaService } from '../../services/sala.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-listar-salas',
  imports: [CommonModule, FormsModule],
  templateUrl: './listar-salas.component.html',
  styleUrl: './listar-salas.component.css'
})
export class ListarSalasComponent {
  salas: Sala[] = [];
  capacidadSeleccionada: number = 0;

  constructor(private salaService: SalaService, private router: Router) {}

  ngOnInit(): void {
    this.cargarSalas();
  }

  cargarSalas(): void {
    this.salaService.getAllSalas().subscribe({
      next: (data) => {
        this.salas = data;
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

  eliminarSala(id: number) {
    if (confirm('¿Estás seguro de que deseas eliminar esta sala?')) {
      this.salaService.eliminarSala(id).subscribe({
        next: () => this.cargarSalas(),
        error: (err) => console.error('Error al eliminar la sala:', err)
      });
    }
  }

  // En SOAP aún no implementamos el filtrado, así que lo dejamos vacío de momento
  filtrarSalas(): void {
    alert('Filtrado aún no implementado en SOAP');
  }

  limpiarFiltros(): void {
    this.capacidadSeleccionada = 0;
    this.cargarSalas();
  }
}
