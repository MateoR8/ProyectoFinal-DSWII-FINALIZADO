import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, map } from 'rxjs';
import { Pelicula } from '../models/pelicula';

@Injectable({
  providedIn: 'root'
})
export class PeliculaService {

  private API_URL = '/ws';

  constructor(private http: HttpClient) {
  }

  // 🟢 LISTAR TODAS LAS PELÍCULAS
  getAllPeliculas(): Observable<Pelicula[]> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:pel="http://example.com/pelicula">
         <soapenv:Header/>
         <soapenv:Body>
            <pel:getAllPeliculasRequest/>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parsePeliculas(res)));
  }

  // 🟢 OBTENER PELÍCULA POR ID
  obtenerPeliculaPorId(id: number): Observable<Pelicula | null> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:pel="http://example.com/pelicula">
         <soapenv:Header/>
         <soapenv:Body>
            <pel:getPeliculaRequest>
              <pel:idpelicula>${id}</pel:idpelicula>
            </pel:getPeliculaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parsePeliculaPorId(res, id)));
  }

  // 🟢 REGISTRAR PELÍCULA
  registrarPelicula(pelicula: Pelicula): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:pel="http://example.com/pelicula">
         <soapenv:Header/>
         <soapenv:Body>
            <pel:registrarPeliculaRequest>
              <pel:nombrepelicula>${pelicula.nombrepelicula}</pel:nombrepelicula>
              <pel:directorpelicula>${pelicula.directorpelicula}</pel:directorpelicula>
              <pel:generopelicula>${pelicula.generopelicula}</pel:generopelicula>
              <pel:duracionpelicula>${pelicula.duracionpelicula}</pel:duracionpelicula>
              <pel:idiomaPelicula>${pelicula.idiomaPelicula}</pel:idiomaPelicula>
              <pel:clasificacionpelicula>${pelicula.clasificacionpelicula}</pel:clasificacionpelicula>
            </pel:registrarPeliculaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ACTUALIZAR PELÍCULA
  actualizarPelicula(pelicula: Pelicula): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:pel="http://example.com/pelicula">
         <soapenv:Header/>
         <soapenv:Body>
            <pel:actualizarPeliculaRequest>
              <pel:idpelicula>${pelicula.idpelicula}</pel:idpelicula>
              <pel:nombrepelicula>${pelicula.nombrepelicula}</pel:nombrepelicula>
              <pel:directorpelicula>${pelicula.directorpelicula}</pel:directorpelicula>
              <pel:generopelicula>${pelicula.generopelicula}</pel:generopelicula>
              <pel:duracionpelicula>${pelicula.duracionpelicula}</pel:duracionpelicula>
              <pel:idiomaPelicula>${pelicula.idiomaPelicula}</pel:idiomaPelicula>
              <pel:clasificacionpelicula>${pelicula.clasificacionpelicula}</pel:clasificacionpelicula>
            </pel:actualizarPeliculaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ELIMINAR PELÍCULA
  eliminarPelicula(id: number): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:pel="http://example.com/pelicula">
         <soapenv:Header/>
         <soapenv:Body>
            <pel:eliminarPeliculaRequest>
              <pel:idpelicula>${id}</pel:idpelicula>
            </pel:eliminarPeliculaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // ⚙️ Enviar petición SOAP genérica
  private enviarPeticionSOAP(body: string): Observable<string> {
    const headers = new HttpHeaders({
      'Content-Type': 'text/xml;charset=UTF-8',
      'Accept': 'text/xml'
    });
    return this.http.post(this.API_URL, body, {headers, responseType: 'text'});
  }

  // 🧩 Parsear listado de películas
  private parsePeliculas(xmlString: string): Pelicula[] {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const items = Array.from(xml.getElementsByTagNameNS('*', 'peliculas'));

    return items.map(p => ({
      idpelicula: Number(p.getElementsByTagNameNS('*', 'idpelicula')[0]?.textContent ?? 0),
      nombrepelicula: p.getElementsByTagNameNS('*', 'nombrepelicula')[0]?.textContent ?? '',
      directorpelicula: p.getElementsByTagNameNS('*', 'directorpelicula')[0]?.textContent ?? '',
      generopelicula: p.getElementsByTagNameNS('*', 'generopelicula')[0]?.textContent ?? '',
      duracionpelicula: p.getElementsByTagNameNS('*', 'duracionpelicula')[0]?.textContent ?? '',
      idiomaPelicula: p.getElementsByTagNameNS('*', 'idiomaPelicula')[0]?.textContent ?? '',
      clasificacionpelicula: p.getElementsByTagNameNS('*', 'clasificacionpelicula')[0]?.textContent ?? ''
    }));
  }

  // 🧩 Parsear una sola película
  private parsePeliculaPorId(xmlString: string, id: number): Pelicula | null {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const node = xml.getElementsByTagNameNS('*', 'getPeliculaResponse')[0];
    if (!node) return null;

    return {
      idpelicula: id,
      nombrepelicula: node.getElementsByTagNameNS('*', 'nombrepelicula')[0]?.textContent ?? '',
      directorpelicula: node.getElementsByTagNameNS('*', 'directorpelicula')[0]?.textContent ?? '',
      generopelicula: node.getElementsByTagNameNS('*', 'generopelicula')[0]?.textContent ?? '',
      duracionpelicula: node.getElementsByTagNameNS('*', 'duracionpelicula')[0]?.textContent ?? '',
      idiomaPelicula: node.getElementsByTagNameNS('*', 'idiomaPelicula')[0]?.textContent ?? '',
      clasificacionpelicula: node.getElementsByTagNameNS('*', 'clasificacionpelicula')[0]?.textContent ?? ''
    };
  }

  // 🧩 Parsear mensaje de respuesta
  private parseMensaje(xmlString: string): string {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    return xml.getElementsByTagNameNS('*', 'mensaje')[0]?.textContent ?? 'Operación completada';

  }
}
