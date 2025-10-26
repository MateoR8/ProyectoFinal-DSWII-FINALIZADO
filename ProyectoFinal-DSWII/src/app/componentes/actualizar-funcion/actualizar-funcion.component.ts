import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { FuncionService } from '../../services/funcion.service';
import { SalaService } from '../../services/sala.service';
import { PeliculaService } from '../../services/pelicula.service';
import { Sala } from '../../models/sala';
import { Pelicula } from '../../models/pelicula';
import { FuncionUpdate } from '../../models/funcion';

@Component({
  selector: 'app-actualizar-funcion',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './actualizar-funcion.component.html',
  styleUrl: './actualizar-funcion.component.css'
})
export class ActualizarFuncionComponent implements OnInit {

  salas: Sala[] = [];
  peliculas: Pelicula[] = [];

  idFuncion: number = 0;
  sala: Sala | null = null;
  pelicula: Pelicula | null = null;
  fechaSeleccionada: string = '';
  horaSeleccionada: string = '';

  constructor(
    private funcionService: FuncionService,
    private salaService: SalaService,
    private peliculaService: PeliculaService,
    private rutaActiva: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.idFuncion = Number(this.rutaActiva.snapshot.paramMap.get('id'));

    this.salaService.getAllSalas().subscribe(salas => {
      this.salas = salas;
      this.peliculaService.getAllPeliculas().subscribe(peliculas => {
        this.peliculas = peliculas;

        this.funcionService.obtenerFuncionPorId(this.idFuncion).subscribe({
          next: data => {
            this.fechaSeleccionada = data!.fechafuncion;
            this.horaSeleccionada = data!.horainicio;
            this.sala = this.salas.find(s => s.idsala === data!.idsala) ?? null;
            this.pelicula = this.peliculas.find(p => p.idpelicula === data!.idpelicula) ?? null;
          },
          error: err => console.error('Error al obtener función:', err)
        });
      });
    });
  }

  actualizarFuncion(): void {
    if (!this.sala || !this.pelicula || !this.fechaSeleccionada || !this.horaSeleccionada) {
      alert('❌ Por favor complete todos los campos correctamente.');
      return;
    }

    const fechaCompleta = new Date(`${this.fechaSeleccionada}T${this.horaSeleccionada}`);

    const payload: FuncionUpdate = {
      idfuncion: this.idFuncion,
      idsala: this.sala.idsala,
      codsala: this.sala.codsala,
      idpelicula: this.pelicula.idpelicula,
      nombrepelicula: this.pelicula.nombrepelicula,
      fechafuncion: this.fechaSeleccionada,
      horainicio: this.horaSeleccionada
    };

    this.funcionService.actualizarFuncion(payload).subscribe({
      next: msg => {
        console.log(msg);
        alert('✅ Función actualizada correctamente');
        this.router.navigate(['/listadoFunciones']);
      },
      error: err => {
        console.error('Error al actualizar la función:', err);
        alert('❌ Error al actualizar la función');
      }
    });
  }

  volverListado(): void {
    this.router.navigate(['/listadoFunciones']);
  }
}
