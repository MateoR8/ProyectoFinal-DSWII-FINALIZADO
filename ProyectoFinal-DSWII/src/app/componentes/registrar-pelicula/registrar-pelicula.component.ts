import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Pelicula } from '../../models/pelicula';
import { PeliculaService } from '../../services/pelicula.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-registrar-pelicula',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './registrar-pelicula.component.html',
  styleUrl: './registrar-pelicula.component.css'
})
export class RegistrarPeliculaComponent {

  nuevaPelicula: Pelicula = {
    idpelicula: 0,
    nombrepelicula: '',
    directorpelicula: '',
    generopelicula: '',
    duracionpelicula: '',
    idiomaPelicula: '',
    clasificacionpelicula: ''
  };

  constructor(private peliculaService: PeliculaService, private router: Router) {}

  registrarPelicula(): void {
    this.peliculaService.registrarPelicula(this.nuevaPelicula).subscribe({
      next: response => {
        console.log('Película registrada con éxito:', response);
        alert('✅ Película registrada correctamente');
        this.router.navigate(['/listadoPeliculas']);
      },
      error: err => {
        console.error('Error al registrar la película:', err);
        alert('❌ Error al registrar la película');
      }
    });
  }

  volverListado(): void {
    this.router.navigate(['/listadoPeliculas']);
  }
}
