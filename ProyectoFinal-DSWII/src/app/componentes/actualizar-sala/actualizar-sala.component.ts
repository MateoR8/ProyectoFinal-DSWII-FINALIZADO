import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Sala } from '../../models/sala';
import { SalaService } from '../../services/sala.service';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-actualizar-sala',
  imports: [CommonModule,FormsModule],
  templateUrl: './actualizar-sala.component.html',
  styleUrl: './actualizar-sala.component.css'
})
export class ActualizarSalaComponent implements OnInit {

  sala: Sala = { idsala: 0, codsala: '', capacidad: 0 };
  cargando = true;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private salaService: SalaService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) {
      this.salaService.obtenerSalaPorId(id).subscribe({
        next: (data) => {
          if (data) {
            this.sala = data;
          } else {
            alert('No se encontró la sala.');
            this.router.navigate(['/listadoSalas']);
          }
          this.cargando = false;
        },
        error: (err) => {
          console.error('Error al obtener la sala:', err);
          this.cargando = false;
        }
      });
    }
  }

  actualizarSala(): void {
    this.salaService.actualizarSala(this.sala).subscribe({
      next: (response) => {
        console.log('Sala actualizada correctamente:', response);
        alert('✅ Sala actualizada con éxito');
        this.router.navigate(['/listadoSalas']);
      },
      error: (err) => {
        console.error('Error al actualizar la sala:', err);
        alert('❌ Error al actualizar la sala');
      }
    });
  }

  volverListado(): void {
    this.router.navigate(['/listadoSalas']);
  }
}
