package com.example.soap;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import org.springframework.context.ApplicationContext;

@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    // ==== Película ====
    @Bean(name = "peliculas")
    public DefaultWsdl11Definition peliculasWsdl(XsdSchema peliculaSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("PeliculaPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://example.com/pelicula");
        wsdl11Definition.setSchema(peliculaSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema peliculaSchema() {
        return new SimpleXsdSchema(new ClassPathResource("pelicula.xsd"));
    }

    // ==== Producto ====
    @Bean(name = "productos")
    public DefaultWsdl11Definition productosWsdl(XsdSchema productoSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("ProductoPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://example.com/producto");
        wsdl11Definition.setSchema(productoSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema productoSchema() {
        return new SimpleXsdSchema(new ClassPathResource("producto.xsd"));
    }

    // ==== Sala ====
    @Bean(name = "salas")
    public DefaultWsdl11Definition salasWsdl(XsdSchema salaSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("SalaPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://example.com/sala");
        wsdl11Definition.setSchema(salaSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema salaSchema() {
        return new SimpleXsdSchema(new ClassPathResource("sala.xsd"));
    }

    // ==== Función ====
    @Bean(name = "funciones")
    public DefaultWsdl11Definition funcionesWsdl(XsdSchema funcionSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("FuncionPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://example.com/funcion");
        wsdl11Definition.setSchema(funcionSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema funcionSchema() {
        return new SimpleXsdSchema(new ClassPathResource("funcion.xsd"));
    }
    
 // ==== Reserva ====
    @Bean(name = "reservas")
    public DefaultWsdl11Definition reservasWsdl(XsdSchema reservaSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("ReservaPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://example.com/reserva");
        wsdl11Definition.setSchema(reservaSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema reservaSchema() {
        return new SimpleXsdSchema(new ClassPathResource("reserva.xsd"));
    }

    
    
}
