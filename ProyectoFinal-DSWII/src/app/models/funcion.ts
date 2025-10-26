import { Pelicula } from "./pelicula";
import { Sala } from "./sala";

export interface Funcion {
  idfuncion: number;
  idsala: number;
  codsala: string;
  idpelicula: number;
  nombrepelicula: string;
  fechafuncion: string;
  horainicio: string;
}

export interface FuncionInserto {
  idsala: number;
  codsala: string;
  idpelicula: number;
  nombrepelicula: string;
  fechafuncion: string;
  horainicio: string;
  sala: Sala | null;
  pelicula: Pelicula | null;
}

export interface FuncionUpdate{
  idfuncion: number;
  idsala: number;
  codsala: string;
  idpelicula: number;
  nombrepelicula: string;
  fechafuncion: string;
  horainicio: string;
}
