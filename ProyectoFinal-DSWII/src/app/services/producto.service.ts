import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, map } from 'rxjs';
import { Producto } from '../models/producto';

@Injectable({
  providedIn: 'root'
})
export class ProductoService {

  private API_URL = '/ws';

  constructor(private http: HttpClient) {}

  // 🟢 LISTAR TODOS LOS PRODUCTOS
  getAllProductos(): Observable<Producto[]> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:prod="http://example.com/producto">
         <soapenv:Header/>
         <soapenv:Body>
            <prod:getAllProductosRequest/>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseProductos(res)));
  }

  // 🟢 OBTENER PRODUCTO POR ID
  obtenerProductoPorId(id: number): Observable<Producto | null> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:prod="http://example.com/producto">
         <soapenv:Header/>
         <soapenv:Body>
            <prod:getProductoRequest>
              <prod:idProducto>${id}</prod:idProducto>
            </prod:getProductoRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseProductoPorId(res, id)));
  }

  // 🟢 REGISTRAR PRODUCTO
  registrarProducto(producto: Producto): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:prod="http://example.com/producto">
         <soapenv:Header/>
         <soapenv:Body>
            <prod:registrarProductoRequest>
              <prod:nombreProducto>${producto.nombreProducto}</prod:nombreProducto>
              <prod:precioProducto>${producto.precioProducto}</prod:precioProducto>
              <prod:marcaProducto>${producto.marcaProducto}</prod:marcaProducto>
            </prod:registrarProductoRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ACTUALIZAR PRODUCTO
  actualizarProducto(producto: Producto): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:prod="http://example.com/producto">
         <soapenv:Header/>
         <soapenv:Body>
            <prod:actualizarProductoRequest>
              <prod:idProducto>${producto.idProducto}</prod:idProducto>
              <prod:nombreProducto>${producto.nombreProducto}</prod:nombreProducto>
              <prod:precioProducto>${producto.precioProducto}</prod:precioProducto>
              <prod:marcaProducto>${producto.marcaProducto}</prod:marcaProducto>
            </prod:actualizarProductoRequest>
         </soapenv:Body>
      </soapenv:Envelope>
    `;
    return this.enviarPeticionSOAP(body).pipe(map(res => this.parseMensaje(res)));
  }

  // 🟢 ELIMINAR PRODUCTO
  eliminarProducto(id: number): Observable<string> {
    const body = `
      <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                        xmlns:prod="http://example.com/producto">
         <soapenv:Header/>
         <soapenv:Body>
            <prod:eliminarProductoRequest>
              <prod:idProducto>${id}</prod:idProducto>
            </prod:eliminarProductoRequest>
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
    return this.http.post(this.API_URL, body, { headers, responseType: 'text' });
  }

  // 🧩 Parsear listado de productos
  private parseProductos(xmlString: string): Producto[] {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const items = Array.from(xml.getElementsByTagNameNS('*', 'productos'));

    return items.map(p => ({
      idProducto: Number(p.getElementsByTagNameNS('*', 'idProducto')[0]?.textContent ?? 0),
      nombreProducto: p.getElementsByTagNameNS('*', 'nombreProducto')[0]?.textContent ?? '',
      precioProducto: Number(p.getElementsByTagNameNS('*', 'precioProducto')[0]?.textContent ?? 0),
      marcaProducto: p.getElementsByTagNameNS('*', 'marcaProducto')[0]?.textContent ?? ''
    }));
  }

  // 🧩 Parsear un solo producto
  private parseProductoPorId(xmlString: string, id: number): Producto | null {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    const node = xml.getElementsByTagNameNS('*', 'getProductoResponse')[0];
    if (!node) return null;

    return {
      idProducto: id,
      nombreProducto: node.getElementsByTagNameNS('*', 'nombreProducto')[0]?.textContent ?? '',
      precioProducto: Number(node.getElementsByTagNameNS('*', 'precioProducto')[0]?.textContent ?? 0),
      marcaProducto: node.getElementsByTagNameNS('*', 'marcaProducto')[0]?.textContent ?? ''
    };
  }

  // 🧩 Parsear mensaje de respuesta
  private parseMensaje(xmlString: string): string {
    const parser = new DOMParser();
    const xml = parser.parseFromString(xmlString, 'text/xml');
    return xml.getElementsByTagNameNS('*', 'mensaje')[0]?.textContent ?? 'Operación completada';
  }
}
