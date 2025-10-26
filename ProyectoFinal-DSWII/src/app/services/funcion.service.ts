import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Funcion } from '../models/funcion';

@Injectable({
  providedIn: 'root'
})
export class FuncionService {

  private API_URL = '/ws';

  constructor(private http: HttpClient) {}

  // 🟢 LISTAR FUNCIONES
  getAllFunciones(): Observable<Funcion[]> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:fun="http://example.com/funcion">
         <soapenv:Header/>
         <soapenv:Body>
            <fun:getAllFuncionesRequest/>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseFunciones(res)));
  }

  // 🟢 OBTENER POR ID
  obtenerFuncionPorId(id: number): Observable<Funcion | null> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:fun="http://example.com/funcion">
         <soapenv:Header/>
         <soapenv:Body>
            <fun:getFuncionRequest>
              <fun:idfuncion>${id}</fun:idfuncion>
            </fun:getFuncionRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseFuncionPorId(res, id)));
  }

  // 🟢 REGISTRAR
  registrarFuncion(funcion: Omit<Funcion, 'idfuncion'>): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:fun="http://example.com/funcion">
         <soapenv:Header/>
         <soapenv:Body>
            <fun:registrarFuncionRequest>
              <fun:idsala>${funcion.idsala}</fun:idsala>
              <fun:codsala>${funcion.codsala}</fun:codsala>
              <fun:idpelicula>${funcion.idpelicula}</fun:idpelicula>
              <fun:nombrepelicula>${funcion.nombrepelicula}</fun:nombrepelicula>
              <fun:fechafuncion>${funcion.fechafuncion}</fun:fechafuncion>
              <fun:horainicio>${funcion.horainicio}</fun:horainicio>
            </fun:registrarFuncionRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ACTUALIZAR
  actualizarFuncion(funcion: Funcion): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:fun="http://example.com/funcion">
         <soapenv:Header/>
         <soapenv:Body>
            <fun:actualizarFuncionRequest>
              <fun:idfuncion>${funcion.idfuncion}</fun:idfuncion>
              <fun:idsala>${funcion.idsala}</fun:idsala>
              <fun:codsala>${funcion.codsala}</fun:codsala>
              <fun:idpelicula>${funcion.idpelicula}</fun:idpelicula>
              <fun:nombrepelicula>${funcion.nombrepelicula}</fun:nombrepelicula>
              <fun:fechafuncion>${funcion.fechafuncion}</fun:fechafuncion>
              <fun:horainicio>${funcion.horainicio}</fun:horainicio>
            </fun:actualizarFuncionRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ELIMINAR
  eliminarFuncion(id: number): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:fun="http://example.com/funcion">
         <soapenv:Header/>
         <soapenv:Body>
            <fun:eliminarFuncionRequest>
              <fun:idfuncion>${id}</fun:idfuncion>
            </fun:eliminarFuncionRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // ⚙️ Enviar petición SOAP
  private enviarPeticionSOAP(body: string): Observable<string> {
    const headers = new HttpHeaders({
      'Content-Type': 'text/xml;charset=UTF-8',
      'Accept': 'text/xml'
    });
    return this.http.post(this.API_URL, body, { headers, responseType: 'text' });
  }

  // 🧩 Parsear listado
  private parseFunciones(xmlString: string): Funcion[] {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const items = Array.from(xml.getElementsByTagNameNS('*', 'funciones'));

    return items.map(f => ({
      idfuncion: Number(f.getElementsByTagNameNS('*', 'idfuncion')[0]?.textContent ?? 0),
      idsala: Number(f.getElementsByTagNameNS('*', 'idsala')[0]?.textContent ?? 0),
      codsala: f.getElementsByTagNameNS('*', 'codsala')[0]?.textContent ?? '',
      idpelicula: Number(f.getElementsByTagNameNS('*', 'idpelicula')[0]?.textContent ?? 0),
      nombrepelicula: f.getElementsByTagNameNS('*', 'nombrepelicula')[0]?.textContent ?? '',
      fechafuncion: f.getElementsByTagNameNS('*', 'fechafuncion')[0]?.textContent ?? '',
      horainicio: f.getElementsByTagNameNS('*', 'horainicio')[0]?.textContent ?? ''
    }));
  }

  // 🧩 Parsear por ID
  private parseFuncionPorId(xmlString: string, id: number): Funcion | null {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const node = xml.getElementsByTagNameNS('*', 'getFuncionResponse')[0];
    if (!node) return null;

    return {
      idfuncion: id,
      idsala: Number(node.getElementsByTagNameNS('*', 'idsala')[0]?.textContent ?? 0),
      codsala: node.getElementsByTagNameNS('*', 'codsala')[0]?.textContent ?? '',
      idpelicula: Number(node.getElementsByTagNameNS('*', 'idpelicula')[0]?.textContent ?? 0),
      nombrepelicula: node.getElementsByTagNameNS('*', 'nombrepelicula')[0]?.textContent ?? '',
      fechafuncion: node.getElementsByTagNameNS('*', 'fechafuncion')[0]?.textContent ?? '',
      horainicio: node.getElementsByTagNameNS('*', 'horainicio')[0]?.textContent ?? ''
    };
  }

  // 🧩 Parsear mensaje
  private parseMensaje(xmlString: string): string {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    return xml.getElementsByTagNameNS('*', 'mensaje')[0]?.textContent ?? 'Operación completada';
  }
}
