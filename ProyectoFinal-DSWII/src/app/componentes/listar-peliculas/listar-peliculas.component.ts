import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Pelicula } from '../../models/pelicula';
import { PeliculaService } from '../../services/pelicula.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-listar-peliculas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './listar-peliculas.component.html',
  styleUrl: './listar-peliculas.component.css'
})
export class ListarPeliculasComponent {
  peliculas: Pelicula[] = [];
  peliculasOriginales: Pelicula[] = [];
  idiomas: string[] = [];
  idiomaSeleccionado: string = '0';

  constructor(private peliculaService: PeliculaService, private router: Router) {}

  ngOnInit(): void {
    this.cargarPeliculas();
  }

  cargarPeliculas(): void {
    this.peliculaService.getAllPeliculas().subscribe(data => {
      this.peliculas = data;
      this.peliculasOriginales = data;
      this.idiomas = [...new Set(data.map(p => p.idiomaPelicula))];
    });
  }

  irAregistrarPelicula(): void {
    this.router.navigate(['/registroPelicula']);
  }

  irActualizarPelicula(id: number): void {
    this.router.navigate(['/actualizarPelicula', id]);
  }

  eliminarPelicula(id: number): void {
    if (confirm('¿Estás seguro de que deseas eliminar esta película?')) {
      this.peliculaService.eliminarPelicula(id).subscribe({
        next: (mensaje) => {
          console.log(mensaje);
          this.cargarPeliculas();
        },
        error: (err) => {
          console.error('Error al eliminar la película:', err);
        }
      });
    }
  }

  filtrarPeliculas(): void {
    if (this.idiomaSeleccionado === '0') {
      this.peliculas = [...this.peliculasOriginales];
    } else {
      this.peliculas = this.peliculasOriginales.filter(p => p.idiomaPelicula === this.idiomaSeleccionado);
    }
  }

  limpiarFiltros(): void {
    this.idiomaSeleccionado = '0';
    this.peliculas = [...this.peliculasOriginales];
  }
}
