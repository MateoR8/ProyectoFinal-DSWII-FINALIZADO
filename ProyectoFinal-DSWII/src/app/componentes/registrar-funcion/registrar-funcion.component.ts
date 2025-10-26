import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { FuncionInserto, Funcion } from '../../models/funcion';
import { FuncionService } from '../../services/funcion.service';
import { Router } from '@angular/router';
import { Sala } from '../../models/sala';
import { Pelicula } from '../../models/pelicula';
import { SalaService } from '../../services/sala.service';
import { PeliculaService } from '../../services/pelicula.service';

@Component({
  selector: 'app-registrar-funcion',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './registrar-funcion.component.html',
  styleUrl: './registrar-funcion.component.css'
})
export class RegistrarFuncionComponent implements OnInit {

  nuevaFuncion: FuncionInserto = {
    idsala: 0,
    codsala: '',
    idpelicula: 0,
    nombrepelicula: '',
    fechafuncion: '',
    horainicio: '',
    sala: null,
    pelicula: null
  };

  salas: Sala[] = [];
  peliculas: Pelicula[] = [];
  funcionesExistentes: Funcion[] = [];

  fechaSeleccionada: string = '';
  horaSeleccionada: string = '';

  constructor(
    private funcionService: FuncionService,
    private salaService: SalaService,
    private peliculaService: PeliculaService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.cargarSalas();
    this.cargarPeliculas();
    this.funcionService.getAllFunciones().subscribe(data => {
      this.funcionesExistentes = data;
      console.log('Funciones existentes cargadas:', data);
    });
  }

  cargarSalas(): void {
    this.salaService.getAllSalas().subscribe(data => {
      console.log('Salas recibidas:', data);
      this.salas = data;
    });
  }

  cargarPeliculas(): void {
    this.peliculaService.getAllPeliculas().subscribe(data => {
      console.log('Películas recibidas:', data);
      this.peliculas = data;
    });
  }

  registrarFuncion(): void {
    console.log('Sala seleccionada:', this.nuevaFuncion.sala);
    console.log('Película seleccionada:', this.nuevaFuncion.pelicula);
    console.log('Fecha seleccionada:', this.fechaSeleccionada);
    console.log('Hora seleccionada:', this.horaSeleccionada);

    if (!this.nuevaFuncion.sala || !this.nuevaFuncion.pelicula || !this.fechaSeleccionada || !this.horaSeleccionada) {
      alert('❌ Por favor complete todos los campos correctamente.');
      return;
    }

    this.nuevaFuncion.idsala = this.nuevaFuncion.sala.idsala;
    this.nuevaFuncion.codsala = this.nuevaFuncion.sala.codsala;
    this.nuevaFuncion.idpelicula = this.nuevaFuncion.pelicula.idpelicula;
    this.nuevaFuncion.nombrepelicula = this.nuevaFuncion.pelicula.nombrepelicula;
    this.nuevaFuncion.fechafuncion = this.fechaSeleccionada;
    this.nuevaFuncion.horainicio = this.horaSeleccionada;

    const conflicto = this.funcionesExistentes.some(f =>
      f.idsala === this.nuevaFuncion.idsala &&
      f.fechafuncion === this.nuevaFuncion.fechafuncion &&
      f.horainicio === this.nuevaFuncion.horainicio
    );

    if (conflicto) {
      alert('❌ Ya existe una función en esa sala, fecha y hora. Elija otro horario.');
      return;
    }

    console.log('Datos finales a registrar:', this.nuevaFuncion);

    this.funcionService.registrarFuncion(this.nuevaFuncion).subscribe({
      next: response => {
        console.log('Función registrada con éxito:', response);
        alert('✅ Función registrada correctamente');
        this.router.navigate(['/listadoFunciones']);
      },
      error: err => {
        console.error('Error al registrar la función:', err);
        alert('❌ Error al registrar la función');
      }
    });
  }

  volverListado(): void {
    this.router.navigate(['/listadoFunciones']);
  }
}
