import {HttpClient, HttpHeaders} from '@angular/common/http';
import { Injectable } from '@angular/core';
import {map, Observable} from 'rxjs';
import { Sala } from '../models/sala';

@Injectable({
  providedIn: 'root'
})
export class SalaService {

  private API_URL = '/ws'; // Proxy ya redirige al backend

  constructor(private http: HttpClient) {}

  // 🟢 LISTAR SALAS
  getAllSalas(): Observable<Sala[]> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:sal="http://example.com/sala">
         <soapenv:Header/>
         <soapenv:Body>
            <sal:getAllSalasRequest/>
         </soapenv:Body>
      </soapenv:Envelope>
    `;

    return this.enviarPeticionSOAP(body)
      .pipe(map(res => this.parseSalas(res)));
  }

  // 🟢 OBTENER SALA POR ID
  obtenerSalaPorId(id: number): Observable<Sala | null> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:sal="http://example.com/sala">
         <soapenv:Header/>
         <soapenv:Body>
            <sal:getSalaRequest>
               <sal:idsala>${id}</sal:idsala>
            </sal:getSalaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;

    return this.enviarPeticionSOAP(body)
      .pipe(map(res => this.parseSalaPorId(res, id)));
  }

  // 🟢 REGISTRAR SALA
  registrarSala(sala: Sala): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:sal="http://example.com/sala">
         <soapenv:Header/>
         <soapenv:Body>
            <sal:registrarSalaRequest>
              <sal:codsala>${sala.codsala}</sal:codsala>
              <sal:capacidad>${sala.capacidad}</sal:capacidad>
            </sal:registrarSalaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;

    return this.enviarPeticionSOAP(body)
      .pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ACTUALIZAR SALA
  actualizarSala(sala: Sala): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:sal="http://example.com/sala">
         <soapenv:Header/>
         <soapenv:Body>
            <sal:actualizarSalaRequest>
              <sal:idsala>${sala.idsala}</sal:idsala>
              <sal:codsala>${sala.codsala}</sal:codsala>
              <sal:capacidad>${sala.capacidad}</sal:capacidad>
            </sal:actualizarSalaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;

    return this.enviarPeticionSOAP(body)
      .pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ELIMINAR SALA
  eliminarSala(id: number): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:sal="http://example.com/sala">
         <soapenv:Header/>
         <soapenv:Body>
            <sal:eliminarSalaRequest>
              <sal:idsala>${id}</sal:idsala>
            </sal:eliminarSalaRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;

    return this.enviarPeticionSOAP(body)
      .pipe(map(res => this.parseMensaje(res)));
  }

  // ⚙️ Enviar petición SOAP genérica
  private enviarPeticionSOAP(body: string): Observable<string> {
    const headers = new HttpHeaders({
      'Content-Type': 'text/xml;charset=UTF-8',
      'Accept': 'text/xml'
    });

    return this.http.post(this.API_URL, body, { headers, responseType: 'text' });
  }

  // 🧩 Parsear listado de salas
  private parseSalas(xmlString: string): Sala[] {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const items = Array.from(xml.getElementsByTagNameNS('*', 'Salas'));

    return items.map(s => ({
      idsala: Number(s.getElementsByTagNameNS('*', 'idsala')[0]?.textContent ?? 0),
      codsala: s.getElementsByTagNameNS('*', 'codsala')[0]?.textContent ?? '',
      capacidad: Number(s.getElementsByTagNameNS('*', 'capacidad')[0]?.textContent ?? 0)
    }));
  }

  // 🧩 Parsear una sola sala
  private parseSalaPorId(xmlString: string, id: number): Sala | null {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const responseNode = xml.getElementsByTagNameNS('*', 'getSalaResponse')[0];

    if (!responseNode) return null;

    return {
      idsala: id, // ✅ ahora sí lo conservas
      codsala: responseNode.getElementsByTagNameNS('*', 'codsala')[0]?.textContent ?? '',
      capacidad: Number(responseNode.getElementsByTagNameNS('*', 'capacidad')[0]?.textContent ?? 0)
    };
  }
  // 🧩 Parsear mensaje de respuesta (registrar / actualizar / eliminar)
  private parseMensaje(xmlString: string): string {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const msg = xml.getElementsByTagNameNS('*', 'mensaje')[0]?.textContent ?? 'Operación completada';
    return msg;
  }
}
