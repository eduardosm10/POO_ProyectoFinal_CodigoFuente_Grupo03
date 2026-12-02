package poo.constructora.gestion;

import poo.constructora.modelo.*;

public class SistemaInmobiliario {
    private Empleado[] empleados;
    private int empleadoCantidad;

    private Proyecto[] proyectos;
    private int proyectoCantidad;

    private Cliente[] clientes;
    private int clienteCantidad;

    private Adicional[] adicionales;
    private int cantidadAdicionales;

    private PaquetePromocional[] paquetes;
    private int paqueteCantidad;

    private Venta[] ventas;
    private int ventaCantidad;

    private Empleado actualUsuario;
    private boolean inicializando = true;

    public SistemaInmobiliario() {
        empleados = new Empleado[50];
        proyectos = new Proyecto[30];
        clientes = new Cliente[100];
        adicionales = new Adicional[100];
        paquetes = new PaquetePromocional[50];
        ventas = new Venta[200];
        cargarDemoData();
        inicializando = false;
    }

    private void cargarDemoData() {
        // RF01 implementación
        registrarEmpleado(new Administrador("10000001", "Carlos", "Mendoza", "admin", "123"));
        registrarEmpleado(new AsesorInmobiliario("20000002", "Valeria", "Rojas", "asesor", "123"));
        registrarEmpleado(new IngenieroResidente("30000003", "Jorge", "Paredes", "ing", "123", "CIP-145890", "PRJ-01"));

        // RF02 implementación
        Proyecto p1 = new Proyecto("PRJ-01", "Residencial Los Álamos", "Av. Primavera 1240", "Surco", 2, 6, Fecha.hoy().sumarMeses(18).toString());
        p1.agregarUnidad(new Flat("A-101", "A", 1, 85.0, 0, 3, "Exterior", 6200));
        p1.agregarUnidad(new Flat("A-502", "A", 5, 90.0, 0, 3, "Exterior", 6200));
        p1.agregarUnidad(new Duplex("A-601", "A", 6, 120.0, 35.0, 4, "Exterior", 6200));
        p1.agregarUnidad(new Flat("B-201", "B", 2, 75.0, 0, 2, "Interior", 6000));
        p1.agregarUnidad(new Penthouse("B-602", "B", 6, 150.0, 50.0, 4, "Exterior", 6500));
        registrarProyecto(p1);

        Proyecto p2 = new Proyecto("PRJ-02", "Condominio Mar Azul", "Av. La Marina 2450", "San Miguel", 2, 8, Fecha.hoy().sumarMeses(24).toString());
        p2.agregarUnidad(new Flat("A-101", "A", 1, 70.0, 0, 2, "Interior", 5400));
        p2.agregarUnidad(new Duplex("A-801", "A", 8, 110.0, 25.0, 3, "Exterior", 5600));
        registrarProyecto(p2);

        // RF03 implementación
        registrarCliente(new ClienteContado("41234567", "Luis", "Torres", "Soltero", "", "999111222", "luis@correo.com", 18000));
        registrarCliente(new ClienteCreditoHipotecario("42345678", "María", "Gómez", "Casado", "Pedro Salazar (DNI 40998877)", "988777666", "maria@correo.com", 14000));
        registrarCliente(new ClienteMivivienda("43456789", "Sofía", "Vargas", "Soltero", "", "977555444", "sofia@correo.com", 9500));

        // RF04 implementación
        Adicional ad1 = new Adicional("ADD-01", "PRJ-01", "Estacionamiento", 35000, 10);
        Adicional ad2 = new Adicional("ADD-02", "PRJ-01", "Depósito", 12000, 8);
        Adicional ad3 = new Adicional("ADD-03", "PRJ-01", "Cocina equipada", 18000, 6);
        registrarAdicional(ad1);
        registrarAdicional(ad2);
        registrarAdicional(ad3);

        PaquetePromocional pq1 = new PaquetePromocional("PCK-01", "PRJ-01", "Paquete full equipado", 58000);
        pq1.addComponent(ad1);
        pq1.addComponent(ad2);
        pq1.addComponent(ad3);
        registrarPaquete(pq1);
    }

    // RF09 implementación
    public Empleado autenticar(String usuario, String contrasena) {
        actualUsuario=null;
        for (int i = 0; i < empleadoCantidad; i++) {
            if (empleados[i].getUsuario().equals(usuario) && empleados[i].getContrasena().equals(contrasena)) {
                actualUsuario = empleados[i];
                return empleados[i];
            }
        }
        return null;
    }

    public void cerrarSesion(){ actualUsuario=null; }
    private void exigir(boolean ok,String mensaje){if(!ok)throw new IllegalArgumentException(mensaje);}
    private void rol(String requeridoRol) {
        exigir(inicializando || (actualUsuario != null && actualUsuario.getRol().equals(requeridoRol)),
                "Acceso denegado para este rol");
    }
    private boolean texto(String x){return x!=null&&!x.trim().isEmpty();}
    private boolean esPositivo(double x){return Utilidades.numeroFinito(x)&&x>0;}
    private boolean validoDinero(double x){return esPositivo(x)&&x<1e12&&Math.abs(x*100-Math.round(x*100))<0.00001;}
    private boolean esNoNegativo(double x){return Utilidades.numeroFinito(x)&&x>=0;}
    private void validarPerson(String dni,String nombres,String apellidos) {
        exigir(dni!=null&&Utilidades.soloDigitos(dni, 8)&&texto(nombres)&&texto(apellidos),"Ingrese DNI de 8 dígitos, nombres y apellidos");
    }
    private int indice(Object[] a,Object x){for(int i=0;i<a.length;i++)if(a[i]==x&&x!=null)return i;return -1;}
    private void quitarEn(Object[] a,int i,int n){exigir(i>=0,"Registro no encontrado");for(int j=i;j<n-1;j++)a[j]=a[j+1];a[n-1]=null;}
    public Empleado buscarEmpleado(String dni){for(int i=0;i<empleadoCantidad;i++)if(empleados[i].getDni().equals(dni))return empleados[i];return null;}
    public Cliente buscarCliente(String dni){for(int i=0;i<clienteCantidad;i++)if(clientes[i].getDni().equals(dni))return clientes[i];return null;}
    public Proyecto buscarProyecto(String codigo){for(int i=0;i<proyectoCantidad;i++)if(proyectos[i].getCodigo().equalsIgnoreCase(codigo))return proyectos[i];return null;}
    public Adicional buscarAdicional(String codigo){for(int i=0;i<cantidadAdicionales;i++)if(adicionales[i].getCodigo().equalsIgnoreCase(codigo))return adicionales[i];return null;}
    public PaquetePromocional buscarPaquete(String codigo){for(int i=0;i<paqueteCantidad;i++)if(paquetes[i].getCodigo().equalsIgnoreCase(codigo))return paquetes[i];return null;}
    public String registrarEmpleado(Empleado e){return guardarEmpleado(null,e);}
    public String guardarEmpleado(Empleado anterior,Empleado e){try{
        rol("Administrador");validarPerson(e.getDni(),e.getNombres(),e.getApellidos());
        exigir(texto(e.getUsuario())&&texto(e.getContrasena()),"Usuario y contraseña obligatorios");
        if(e instanceof IngenieroResidente) {
            IngenieroResidente ingenieroRegistrar=(IngenieroResidente)e;
            exigir(texto(ingenieroRegistrar.getCip())&&(inicializando||buscarProyecto(ingenieroRegistrar.getAsignadoProyectoCodigo())!=null),"Se requiere CIP y un proyecto existente");
        }
        for(int i=0;i<empleadoCantidad;i++)if(empleados[i]!=anterior)exigir(!empleados[i].getDni().equals(e.getDni())&&!empleados[i].getUsuario().equalsIgnoreCase(e.getUsuario()),"DNI o usuario duplicado");
        if(anterior==null){exigir(empleadoCantidad<empleados.length,"Capacidad de empleados agotada");empleados[empleadoCantidad++]=e;}
        else {int i=indice(empleados,anterior);exigir(i>=0,"Empleado no encontrado");exigir(anterior!=actualUsuario||e instanceof Administrador,"No puede cambiar su propio rol");
            for(int j=0;j<ventaCantidad;j++)if(ventas[j].getAsesor()==anterior)exigir(e instanceof AsesorInmobiliario,"El empleado tiene historial de ventas");
            for(int j=0;j<ventaCantidad;j++)if(ventas[j].getAsesor()==anterior)ventas[j].setAsesor((AsesorInmobiliario)e);
            empleados[i]=e;if(actualUsuario==anterior)actualUsuario=e;}
        return "OK";
    }catch(IllegalArgumentException ex){return ex.getMessage();}}
    public boolean eliminarEmpleado(String dni) {
        rol("Administrador");
        Empleado e=buscarEmpleado(dni);
        exigir(e!=null&&e!=actualUsuario,"No se puede eliminar al usuario actual o a un empleado inexistente");
        for(int i=0;i<ventaCantidad;i++)exigir(ventas[i].getAsesor()!=e,"El empleado tiene historial de ventas");
        quitarEn(empleados,indice(empleados,e),empleadoCantidad--);
        return true;
    }
    public String registrarProyecto(Proyecto p){return guardarProyecto(null,p);}
    public String guardarProyecto(Proyecto anterior,Proyecto p){try{
        rol("Administrador");exigir(texto(p.getCodigo())&&texto(p.getNombre())&&texto(p.getDireccion())&&texto(p.getDistrito()),"Complete los campos del proyecto");
        exigir(p.getCantidadTorres()>=1&&p.getCantidadTorres()<=26&&p.getPisosPorTorre()>=1&&p.getPisosPorTorre()<=100,"Torres 1-26, pisos 1-100");
        Fecha.desdeTexto(p.getFechaEntrega());
        exigir(buscarProyecto(p.getCodigo())==null||buscarProyecto(p.getCodigo())==anterior,"Código de proyecto duplicado");
        if(anterior==null){exigir(proyectoCantidad<proyectos.length,"Capacidad de proyectos agotada");proyectos[proyectoCantidad++]=p;}
        else {exigir(indice(proyectos,anterior)>=0,"Proyecto no encontrado");
            for(int i=0;i<anterior.getCantidadUnidades();i++) {
                UnidadInmobiliaria u=anterior.getUnidades()[i];
                exigir(p.getTorreIndice(u.getTorre())>=0&&u.getPiso()<=p.getPisosPorTorre(),"Una unidad existente queda fuera de las nuevas dimensiones");
            }
            for(int i=p.getCantidadTorres();i<anterior.getCantidadTorres();i++)exigir(anterior.calcularAvancePonderadoTorre(i)==0,"La torre tiene registros de avance");
            String anteriorCodigo=anterior.getCodigo();for(int i=0;i<cantidadAdicionales;i++)if(adicionales[i].getProyectoCodigo().equalsIgnoreCase(anteriorCodigo))adicionales[i].setProyectoCodigo(p.getCodigo());
            for(int i=0;i<paqueteCantidad;i++)if(paquetes[i].getProyectoCodigo().equalsIgnoreCase(anteriorCodigo))paquetes[i].setProyectoCodigo(p.getCodigo());
            for(int i=0;i<empleadoCantidad;i++)if(empleados[i] instanceof IngenieroResidente) {
                IngenieroResidente ingenieroRegistrar=(IngenieroResidente)empleados[i];
                if(ingenieroRegistrar.getAsignadoProyectoCodigo().equalsIgnoreCase(anteriorCodigo))ingenieroRegistrar.setAsignadoProyectoCodigo(p.getCodigo());
            }
            anterior.setCodigo(p.getCodigo());
            anterior.setNombre(p.getNombre());
            anterior.setDireccion(p.getDireccion());
            anterior.setDistrito(p.getDistrito());
            anterior.setEntregaFecha(p.getFechaEntrega());
            anterior.redimensionarProyecto(p.getCantidadTorres(),p.getPisosPorTorre());
        }
        return "OK";
    }catch(RuntimeException ex){return ex.getMessage();}}
    public boolean eliminarProyecto(String codigo) {
        rol("Administrador");
        Proyecto p=buscarProyecto(codigo);
        exigir(p!=null&&p.getCantidadUnidades()==0,"Proyecto inexistente o con unidades");
        for(int i=0;i<cantidadAdicionales;i++)exigir(!adicionales[i].getProyectoCodigo().equalsIgnoreCase(codigo),"El proyecto tiene adicionales");
        for(int i=0;i<paqueteCantidad;i++)exigir(!paquetes[i].getProyectoCodigo().equalsIgnoreCase(codigo),"El proyecto tiene paquetes");
        for(int i=0;i<empleadoCantidad;i++)if(empleados[i] instanceof IngenieroResidente)exigir(!((IngenieroResidente)empleados[i]).getAsignadoProyectoCodigo().equalsIgnoreCase(codigo),"Proyecto asignado a un ingeniero");
        quitarEn(proyectos,indice(proyectos,p),proyectoCantidad--);
        return true;
    }
    public String guardarUnidad(Proyecto p,UnidadInmobiliaria anterior,UnidadInmobiliaria u){try{
        rol("Administrador");
        exigir(indice(proyectos,p)>=0&&texto(u.getCodigo()),"Se requiere código de proyecto y unidad");
        exigir(p.getTorreIndice(u.getTorre())>=0&&u.getPiso()>0&&u.getPiso()<=p.getPisosPorTorre(),"Torre o piso fuera de rango");
        exigir(esPositivo(u.getAreaTechada())&&esNoNegativo(u.getAreaLibre())&&esPositivo(u.getPrecioBasePorM2())&&u.getDormitorios()>0&&("Exterior".equals(u.getVista())||"Interior".equals(u.getVista())),"Áreas, precio, dormitorios o vista inválidos");
        exigir(p.buscarUnidad(u.getCodigo())==null||p.buscarUnidad(u.getCodigo())==anterior,"Código de unidad duplicado");
        if(anterior==null)exigir(p.agregarUnidad(u),"Capacidad de unidades agotada");
        else {
            for(int i=0;i<ventaCantidad;i++)exigir(ventas[i].getUnidad()!=anterior,"La unidad tiene historial de ventas");
            exigir(p.reemplazarUnidad(anterior,u),"Unidad no encontrada");
        }return "OK";
    }catch(IllegalArgumentException ex){return ex.getMessage();}}
    public boolean eliminarUnidad(Proyecto p,String codigo) {
        rol("Administrador");
        exigir(indice(proyectos,p)>=0,"Proyecto no registrado");
        UnidadInmobiliaria u=p.buscarUnidad(codigo);
        exigir(u!=null,"Unidad no encontrada");
        for(int i=0;i<ventaCantidad;i++)exigir(ventas[i].getUnidad()!=u,"La unidad tiene historial de ventas");
        return p.eliminarUnidad(codigo);
    }
    public String registrarCliente(Cliente c){return guardarCliente(null,c);}
    public String guardarCliente(Cliente anterior,Cliente c){try{
        rol("Asesor Inmobiliario");
        validarPerson(c.getDni(),c.getNombres(),c.getApellidos());
        exigir(texto(c.getEstadoCivil())&&texto(c.getTelefono())&&texto(c.getCorreo())&&Utilidades.correoValido(c.getCorreo())&&esPositivo(c.getIngresoFamiliar()),"Datos del cliente inválidos");
        if(c.getEstadoCivil().startsWith("Casado"))exigir(texto(c.getDatosConyuge()),"Se requieren datos del cónyuge");
        exigir(buscarCliente(c.getDni())==null||buscarCliente(c.getDni())==anterior,"DNI de cliente duplicado");
        if(anterior==null) {
            exigir(clienteCantidad<clientes.length,"Capacidad de clientes agotada");
            clientes[clienteCantidad++]=c;
        }else {
            int i=indice(clientes,anterior);
            exigir(i>=0,"Cliente no encontrado");
            for(int j=0;j<ventaCantidad;j++)if(ventas[j].getCliente()==anterior)exigir(c.getModalidadCompra().equals(anterior.getModalidadCompra()),"No se puede cambiar la modalidad con historial de ventas");
            for(int j=0;j<ventaCantidad;j++)if(ventas[j].getCliente()==anterior)ventas[j].setCliente(c);
            clientes[i]=c;
        }return "OK";
    }catch(IllegalArgumentException ex){return ex.getMessage();}}
    public boolean eliminarCliente(String dni) {
        rol("Asesor Inmobiliario");
        Cliente c=buscarCliente(dni);
        exigir(c!=null,"Cliente no encontrado");
        for(int i=0;i<ventaCantidad;i++)exigir(ventas[i].getCliente()!=c,"El cliente tiene historial de ventas");
        quitarEn(clientes,indice(clientes,c),clienteCantidad--);
        return true;
    }
    public String registrarAdicional(Adicional a){return guardarAdicional(null,a);}
    public String guardarAdicional(Adicional anterior,Adicional a) {
        try {
            rol("Administrador");
            exigir(texto(a.getCodigo())&&texto(a.getNombre())&&buscarProyecto(a.getProyectoCodigo())!=null&&esPositivo(a.getPrecio())&&a.getStockDisponible()>=0,"Campos de adicional inválidos");
            exigir(buscarAdicional(a.getCodigo())==null||buscarAdicional(a.getCodigo())==anterior,"Código de adicional duplicado");
            if(anterior==null) {
                exigir(cantidadAdicionales<adicionales.length,"Capacidad de adicionales agotada");
                adicionales[cantidadAdicionales++]=a;
            }else {
                exigir(anterior.getProyectoCodigo().equalsIgnoreCase(a.getProyectoCodigo()),"No se puede cambiar el proyecto del adicional");
                anterior.setCodigo(a.getCodigo());
                anterior.setNombre(a.getNombre());
                anterior.setPrecio(a.getPrecio());
                anterior.setDisponibleStock(a.getStockDisponible());
            }return "OK";
        }catch(IllegalArgumentException ex) {
            return ex.getMessage();
        }
    }
    public boolean eliminarAdicional(String codigo) {
        rol("Administrador");
        Adicional a=buscarAdicional(codigo);
        exigir(a!=null,"Adicional no encontrado");
        for(int i=0;i<paqueteCantidad;i++)for(int j=0;j<paquetes[i].getCantidadAdicionales();j++)exigir(paquetes[i].getAdicionalesIncluidos()[j]!=a,"El adicional pertenece a un paquete");
        for(int i=0;i<ventaCantidad;i++)exigir(ventas[i].cantidadDeAdicional(a)==0,"El adicional tiene historial de ventas");
        quitarEn(adicionales,indice(adicionales,a),cantidadAdicionales--);
        return true;
    }
    public String registrarPaquete(PaquetePromocional p){return guardarPaquete(null,p);}
    public String guardarPaquete(PaquetePromocional anterior,PaquetePromocional p) {
        try {
            rol("Administrador");
            exigir(texto(p.getCodigo())&&texto(p.getNombre())&&buscarProyecto(p.getProyectoCodigo())!=null&&esPositivo(p.getPromocionalPrecio())&&p.getCantidadAdicionales()>0,"Campos de paquete inválidos");
            for(int i=0;i<p.getCantidadAdicionales();i++) {
                Adicional a=p.getAdicionalesIncluidos()[i];
                exigir(indice(adicionales,a)>=0&&a.getProyectoCodigo().equalsIgnoreCase(p.getProyectoCodigo()),"Los componentes del paquete deben pertenecer al proyecto");
            }exigir(buscarPaquete(p.getCodigo())==null||buscarPaquete(p.getCodigo())==anterior,"Código de paquete duplicado");
            if(anterior==null) {
                exigir(paqueteCantidad<paquetes.length,"Capacidad de paquetes agotada");
                paquetes[paqueteCantidad++]=p;
            }else {
                int i=indice(paquetes,anterior);
                exigir(i>=0,"Paquete no encontrado");
                paquetes[i]=p;
            }return "OK";
        }catch(IllegalArgumentException ex) {
            return ex.getMessage();
        }
    }
    public boolean eliminarPaquete(String codigo) {
        rol("Administrador");
        PaquetePromocional p=buscarPaquete(codigo);
        exigir(p!=null,"Paquete no encontrado");
        quitarEn(paquetes,indice(paquetes,p),paqueteCantidad--);
        return true;
    }
    private void validarComprobante(String tipo,String ruc,String razonSocial) {
        exigir("Boleta".equals(tipo)||"Factura".equals(tipo),"Tipo de comprobante inválido");
        if("Factura".equals(tipo))exigir(ruc!=null&&Utilidades.soloDigitos(ruc, 11)&&texto(razonSocial),"La factura requiere RUC de 11 dígitos y razón social");
    }
    public String registrarVenta(Proyecto proyectoRegistrar,UnidadInmobiliaria unidadRegistrar,Cliente clienteRegistrar,AsesorInmobiliario asesor,String copropietarios,Adicional[] seleccionadoAdicionales,int seleccionadoAdicionalCantidad,PaquetePromocional seleccionadoPaquete,double cuotaInicial,int cantidadCuotas,double separacionDeposito,String comprobanteTipo,String ruc,String razonSocial) {
        try {
        rol("Asesor Inmobiliario");
        actualizarEstadosActuales();
        exigir(asesor==actualUsuario&&indice(proyectos,proyectoRegistrar)>=0&&unidadRegistrar!=null&&proyectoRegistrar.buscarUnidad(unidadRegistrar.getCodigo())==unidadRegistrar&&indice(clientes,clienteRegistrar)>=0,"Asesor, proyecto, unidad o cliente inválido");
        exigir("Disponible".equals(unidadRegistrar.getEstado()),"Unidad "+unidadRegistrar.getCodigo()+" no está disponible");
        exigir(cantidadCuotas>=1&&cantidadCuotas<=24&&validoDinero(cuotaInicial)&&validoDinero(separacionDeposito)&&separacionDeposito<=cuotaInicial,"Cuota inicial, depósito o cantidad de cuotas inválidos (1-24)");
        exigir(ventaCantidad<ventas.length,"Capacidad de ventas agotada");
        exigir(seleccionadoAdicionales!=null&&seleccionadoAdicionalCantidad>=0&&seleccionadoAdicionalCantidad<=seleccionadoAdicionales.length,"Adicionales inválidos");
        int[] requeridoStock=new int[adicionales.length];
        double monto=0;
        for(int i=0;i<seleccionadoAdicionalCantidad;i++) {
            Adicional a=seleccionadoAdicionales[i];
            int j=indice(adicionales,a);
            exigir(j>=0&&a.getProyectoCodigo().equalsIgnoreCase(proyectoRegistrar.getCodigo()),"El adicional no pertenece al proyecto");
            requeridoStock[j]++;
            monto+=a.getPrecio();
        }
        if(seleccionadoPaquete!=null) {
            exigir(indice(paquetes,seleccionadoPaquete)>=0&&seleccionadoPaquete.getProyectoCodigo().equalsIgnoreCase(proyectoRegistrar.getCodigo()),"El paquete no pertenece al proyecto");
            for(int i=0;i<seleccionadoPaquete.getCantidadAdicionales();i++) {
                int j=indice(adicionales,seleccionadoPaquete.getAdicionalesIncluidos()[i]);
                exigir(j>=0,"Componente del paquete no disponible");
                requeridoStock[j]++;
            }monto+=seleccionadoPaquete.getPromocionalPrecio();
        }
        for(int i=0;i<cantidadAdicionales;i++)exigir(requeridoStock[i]<=adicionales[i].getStockDisponible(),"Stock combinado insuficiente: "+adicionales[i].getNombre());
        double precio=unidadRegistrar.calcularPrecioFinal(),total=Math.round((precio+monto-clienteRegistrar.calcularDescuentoOBono(precio))*100)/100.0;
        exigir(esPositivo(total)&&cuotaInicial<=total&&cuotaInicial>=total*clienteRegistrar.getTasaInicialMinima(),"La cuota inicial debe estar entre S/ "+(Utilidades.decimales(total*clienteRegistrar.getTasaInicialMinima()))+" y S/ "+total);
        double directoMonto=(total-cuotaInicial)*(clienteRegistrar instanceof ClienteContado?1:0.30);
        double cuotaMaxima = Math.ceil(Math.round(directoMonto * 100) / (double) cantidadCuotas) / 100;
        double cuotaConIgv = cuotaMaxima + Math.round(cuotaMaxima * 0.09 * 100) / 100.0;
        exigir(cuotaConIgv <= clienteRegistrar.getIngresoFamiliar() * 0.30,
                "La cuota mensual con IGV supera el 30% del ingreso familiar");
        exigir(Math.round(directoMonto * 100)==0||!Fecha.hoy().sumarMeses(cantidadCuotas).esPosterior(Fecha.desdeTexto(proyectoRegistrar.getFechaEntrega())),"Las cuotas deben finalizar antes de la entrega estimada");
        validarComprobante(comprobanteTipo,ruc,razonSocial);
        Venta v=new Venta(proyectoRegistrar,unidadRegistrar,clienteRegistrar,asesor,copropietarios,seleccionadoAdicionales,seleccionadoAdicionalCantidad,seleccionadoPaquete,cuotaInicial,cantidadCuotas,separacionDeposito);
        v.agregarComprobante(new ComprobantePago(comprobanteTipo,ruc,razonSocial,Fecha.hoy().toString(),"Separación "+v.getNumeroContrato(),separacionDeposito));
        for(int i=0;i<cantidadAdicionales;i++)adicionales[i].setDisponibleStock(adicionales[i].getStockDisponible()-requeridoStock[i]);
        unidadRegistrar.setEstado("Separada");
        ventas[ventaCantidad++]=v;
        return "OK:"+v.getNumeroContrato();
    }catch(IllegalArgumentException ex){return ex.getMessage();}}
    public void actualizarEstadosActuales(){actualizarEstados(Fecha.hoy());}
    public void actualizarEstados(Fecha fecha) {
        for(int i=0;i<ventaCantidad;i++) {
            Venta v=ventas[i];
            if(v.getEstadoVenta().equals("Separada")&&!fecha.esAnterior(v.getFechaSeparacion().sumarDias(15))) {
                v.setEstadoVenta("Desistida");
                v.getUnidad().setEstado("Disponible");
                for(int j=0;j<cantidadAdicionales;j++)adicionales[j].setDisponibleStock(adicionales[j].getStockDisponible()+v.cantidadDeAdicional(adicionales[j]));
                v.registrarHistorial("Separación vencida; unidad y stock liberados", fecha);
            }else v.actualizarMora(fecha);
        }
    }
    private void exigirActiveVenta(Venta v) {
        exigir(indice(ventas,v)>=0&&(v.getEstadoVenta().equals("Contrato Firmado")||v.getEstadoVenta().equals("En Morosidad")),"Se requiere un contrato firmado activo");
    }
    private ComprobantePago registrarPago(Venta v,String concepto,double capital,double moraInteres,String tipo,String ruc,String razonSocial) {
        validarComprobante(tipo,ruc,razonSocial);
        ComprobantePago c=new ComprobantePago(tipo,ruc,razonSocial,Fecha.hoy().toString(),concepto,capital,moraInteres);
        v.agregarComprobante(c);
        return c;
    }
    public ComprobantePago firmarContrato(Venta v,String tipo,String ruc,String razonSocial) {
        rol("Asesor Inmobiliario");
        actualizarEstadosActuales();
        exigir(indice(ventas,v)>=0&&v.getEstadoVenta().equals("Separada"),"La separación no está activa");
        validarComprobante(tipo,ruc,razonSocial);
        double saldo=Math.round((v.getCuotaInicial()-v.getDepositoSeparacion())*100)/100.0;
        ComprobantePago c=saldo>0?registrarPago(v,"Cuota inicial "+v.getNumeroContrato(),saldo,0,tipo,ruc,razonSocial):null;
        v.setEstadoVenta("Contrato Firmado");
        v.getUnidad().setEstado("Vendida");
        v.registrarHistorial("Contrato firmado y cuota inicial completada");
        return c;
    }
    public ComprobantePago pagarCuota(Venta v,int number,String tipo,String ruc,String razonSocial) {
        rol("Asesor Inmobiliario");
        actualizarEstadosActuales();
        exigirActiveVenta(v);
        exigir(number>=1&&number<=v.getCantidadCuotas(),"Cuota inválida");
        CuotaPago q=v.getCronograma()[number-1];
        exigir(!q.estaPagada(),"Cuota ya pagada");
        ComprobantePago c=registrarPago(v,"Cuota "+number,q.getMonto(),q.getInteresMoratorio(),tipo,ruc,razonSocial);
        q.setPagada(true);
        v.registrarHistorial("Cuota pagada: "+number);
        v.actualizarMora(Fecha.hoy());
        return c;
    }
    public ComprobantePago registrarBancoDesembolso(Venta v,String tipo,String ruc,String razonSocial) {
        rol("Asesor Inmobiliario");
        actualizarEstadosActuales();
        exigirActiveVenta(v);
        double monto=v.esperadoBancoMonto();
        exigir(monto>0&&v.getDesembolsoBanco()==0,"No hay desembolso bancario pendiente");
        ComprobantePago c=registrarPago(v,"Desembolso bancario",monto,0,tipo,ruc,razonSocial);
        v.setBancoDesembolso(monto);
        v.registrarHistorial("Desembolso bancario registrado");
        return c;
    }
    public boolean esAsignadoProyecto(Proyecto p) {
        return actualUsuario instanceof IngenieroResidente&&p!=null&&((IngenieroResidente)actualUsuario).getAsignadoProyectoCodigo().equalsIgnoreCase(p.getCodigo());
    }
    public void registrarAvance(Proyecto p,int torre,double estructuras,double albanileria,double instalaciones,double acabados) {
        rol("Ingeniero Residente");
        exigir(indice(proyectos,p)>=0&&esAsignadoProyecto(p)&&torre>=0&&torre<p.getCantidadTorres(),"Proyecto o torre no asignado");
        double[] values= {
            estructuras,albanileria,instalaciones,acabados
        };
        for(int i=0;i<4;i++)exigir(esNoNegativo(values[i])&&values[i]<=100&&values[i]>=p.getPartidaAvance()[torre][i],"Avance entre 0 y 100, sin disminuir");
        p.registrarTorreAvance(torre,estructuras,albanileria,instalaciones,acabados,actualUsuario.getNombreCompleto());
    }
    public void entregar(Venta v) {
        rol("Ingeniero Residente");
        actualizarEstadosActuales();
        exigirActiveVenta(v);
        exigir(esAsignadoProyecto(v.getProyecto()),"Proyecto no asignado");
        int t=v.getProyecto().getTorreIndice(v.getUnidad().getTorre());
        exigir(t>=0&&v.getProyecto().calcularAvancePonderadoTorre(t)>=100&&v.getSaldoPendiente()==0,"La entrega requiere 100% de avance y saldo cero");
        v.setEstadoVenta("Entregada");
        v.getUnidad().setEstado("Entregada");
        v.registrarHistorial("Unidad entregada");
    }
    public void registrarGarantiaObservacion(Venta v,String texto) {
        rol("Ingeniero Residente");
        exigir(indice(ventas,v)>=0&&esAsignadoProyecto(v.getProyecto())&&v.getEstadoVenta().equals("Entregada")&&texto(texto),"Se requiere unidad entregada y detalle de garantía");
        v.agregarGarantiaObservacion(texto);
    }
    public void cerrarGarantiaObservacion(Venta v,int number) {
        rol("Ingeniero Residente");
        exigir(indice(ventas,v)>=0&&esAsignadoProyecto(v.getProyecto())&&v.getEstadoVenta().equals("Entregada"),"Se requiere unidad entregada en el proyecto asignado");
        v.cerrarGarantiaObservacion(number);
    }

    // RF08: ingresos efectivos por proyecto en un intervalo inclusivo.
    // Las categorías se distribuyen proporcionalmente al capital recibido.
    public double[] calcularIngresos(Proyecto proyecto, Fecha desde, Fecha hasta) {
        rol("Administrador");
        exigir(indice(proyectos, proyecto) >= 0, "Proyecto no registrado");
        exigir(desde != null && hasta != null && !hasta.esAnterior(desde), "Rango de fechas inválido");
        double[] montos = new double[5];
        for (int i = 0; i < ventaCantidad; i++) {
            Venta venta = ventas[i];
            if (venta.getProyecto() != proyecto) continue;
            for (int j = 0; j < venta.getCantidadComprobantes(); j++) {
                ComprobantePago comprobante = venta.getComprobantes()[j];
                Fecha fecha = Fecha.desdeTexto(comprobante.getFecha());
                if (fecha.esAnterior(desde) || fecha.esPosterior(hasta)) continue;
                double capital = comprobante.getCapital();
                double proporcion = capital / venta.getPrecioTotalVenta();
                double unidad = Math.round(proporcion * (venta.getPrecioUnidad() - venta.getDescuentoOBono()) * 100) / 100.0;
                double adicional = Math.round(proporcion * venta.getMontoAdicionales() * 100) / 100.0;
                double paquete = Math.round(proporcion * venta.getMontoPaquete() * 100) / 100.0;
                // Asigna el ajuste de centavos a una categoría realmente vendida.
                double ajuste = Math.round((capital - unidad - adicional - paquete) * 100) / 100.0;
                unidad += ajuste;
                montos[0] += unidad;
                montos[1] += adicional;
                montos[2] += paquete;
                montos[3] += comprobante.getMoraInteresMonto();
                montos[4] += comprobante.getIgv();
            }
        }
        return montos;
    }

    public Empleado[] getEmpleados() { return empleados; }
    public int getCantidadEmpleados() { return empleadoCantidad; }
    public Proyecto[] getProyectos() { return proyectos; }
    public int getCantidadProyectos() { return proyectoCantidad; }
    public Cliente[] getClientes() { return clientes; }
    public int getCantidadClientes() { return clienteCantidad; }
    public Adicional[] getAdicionales() { return adicionales; }
    public int getCantidadAdicionales() { return cantidadAdicionales; }
    public PaquetePromocional[] getPaquetes() { return paquetes; }
    public int getCantidadPaquetes() { return paqueteCantidad; }
    public Venta[] getVentas() { return ventas; }
    public int getCantidadVentas() { return ventaCantidad; }
    public Empleado getActualUsuario() { return actualUsuario; }
}
