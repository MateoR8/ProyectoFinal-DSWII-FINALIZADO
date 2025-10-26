import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Producto } from '../../models/producto';
import { ProductoService } from '../../services/producto.service';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-actualizar-producto',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './actualizar-producto.component.html',
  styleUrl: './actualizar-producto.component.css'
})
export class ActualizarProductoComponent implements OnInit {

  producto: Producto = {
    idProducto: 0,
    nombreProducto: "",
    precioProducto: 0,
    marcaProducto: ""
  };

  constructor(
    private productoService: ProductoService,
    private rutaActiva: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = Number(this.rutaActiva.snapshot.paramMap.get('id'));
    if (!isNaN(id)) {
      this.productoService.obtenerProductoPorId(id).subscribe({
        next: data => {
          if (data) {
            this.producto = data;
          } else {
            alert('No se encontró el producto.');
            this.router.navigate(['/listadoProductos']);
          }
        },
        error: err => {
          console.error('Error al obtener producto:', err);
          alert('Error al cargar los datos del producto.');
        }
      });
    } else {
      alert('ID inválido en la ruta.');
      this.router.navigate(['/listadoProductos']);
    }
  }

  actualizarProducto(): void {
    this.productoService.actualizarProducto(this.producto).subscribe({
      next: msg => {
        console.log(msg);
        alert('✅ Producto actualizado con éxito');
        this.router.navigate(['/listadoProductos']);
      },
      error: err => {
        console.error('Error al actualizar:', err);
        alert('❌ Error al actualizar el producto');
      }
    });
  }

  volverListado(): void {
    this.router.navigate(['/listadoProductos']);
  }
}
