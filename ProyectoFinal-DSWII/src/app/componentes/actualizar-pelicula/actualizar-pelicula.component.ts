import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Pelicula } from '../../models/pelicula';
import { PeliculaService } from '../../services/pelicula.service';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-actualizar-pelicula',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './actualizar-pelicula.component.html',
  styleUrl: './actualizar-pelicula.component.css'
})
export class ActualizarPeliculaComponent implements OnInit {

  pelicula: Pelicula = {
    idpelicula: 0,
    nombrepelicula: '',
    directorpelicula: '',
    generopelicula: '',
    duracionpelicula: '',
    idiomaPelicula: '',
    clasificacionpelicula: ''
  };

  constructor(
    private peliculaService: PeliculaService,
    private rutaActiva: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = Number(this.rutaActiva.snapshot.paramMap.get('id'));
    if (!isNaN(id)) {
      this.peliculaService.obtenerPeliculaPorId(id).subscribe({
        next: data => {
          if (data) {
            this.pelicula = data;
          } else {
            alert('No se encontró la película.');
            this.router.navigate(['/listadoPeliculas']);
          }
        },
        error: err => {
          console.error('Error al obtener película:', err);
          alert('Error al cargar los datos de la película.');
        }
      });
    } else {
      alert('ID inválido en la ruta.');
      this.router.navigate(['/listadoPeliculas']);
    }
  }

  actualizarPelicula(): void {
    this.peliculaService.actualizarPelicula(this.pelicula).subscribe({
      next: msg => {
        console.log(msg);
        alert('✅ Película actualizada con éxito');
        this.router.navigate(['/listadoPeliculas']);
      },
      error: err => {
        console.error('Error al actualizar:', err);
        alert('❌ Error al actualizar la película');
      }
    });
  }

  volverListado(): void {
    this.router.navigate(['/listadoPeliculas']);
  }
}
