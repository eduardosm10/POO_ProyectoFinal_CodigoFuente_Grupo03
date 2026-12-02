package poo.constructora;

import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

/** Standalone tests: no JUnit or external dependencies. */
public class PruebasProyecto {
    private static int aprobadas;
    private static void comprobar(String nombre, boolean ok) {
        if (!ok) throw new AssertionError(nombre);
        System.out.println("PASS | " + nombre);
        aprobadas++;
    }
    private static void rejected(String nombre, Runnable action) {
        try { action.run(); } catch (IllegalArgumentException e) { comprobar(nombre, true); return; }
        throw new AssertionError("Rechazo esperado: " + nombre);
    }
    private static boolean ok(String result) { return result.equals("OK") || result.startsWith("OK:"); }
    private static boolean equal(double a, double b) { return Math.abs(a-b)<0.011; }
    private static String reserve(SistemaInmobiliario s,Proyecto p,UnidadInmobiliaria u,Cliente c,Adicional[] a,PaquetePromocional pack,double initial,int n,double dep,String tipo,String ruc,String nombre) {
        return s.registrarVenta(p,u,c,(AsesorInmobiliario)s.getActualUsuario(),"",a,a.length,pack,initial,n,dep,tipo,ruc,nombre);
    }
    public static void main(String[] args) {
        SistemaInmobiliario s=new SistemaInmobiliario();
        comprobar("Datos de prueba inicializados",s.getCantidadEmpleados()==3&&s.getCantidadProyectos()==2&&s.getCantidadClientes()==3&&s.getCantidadPaquetes()==1);
        comprobar("RF09 invalid credentials",s.autenticar("admin","bad")==null);
        comprobar("RF09 unauthenticated write blocked",!ok(s.registrarEmpleado(new Administrador("12345678","Test","Usuario","test","123"))));
        comprobar("RF09 administrator login",s.autenticar("admin","123") instanceof Administrador);
        comprobar("RF01 duplicate DNI",!ok(s.registrarEmpleado(new Administrador("10000001","A","B","test","123"))));
        comprobar("RF01 duplicate username",!ok(s.registrarEmpleado(new Administrador("12345678","A","B","admin","123"))));
        comprobar("RF01 invalid engineer project",!ok(s.registrarEmpleado(new IngenieroResidente("12345678","A","B","eng2","123","CIP","NINGUNO"))));
        Empleado emp=new AsesorInmobiliario("12345678","A","B","test","123");
        comprobar("RF01 add employee",ok(s.registrarEmpleado(emp)));
        comprobar("RF01 modify employee",ok(s.guardarEmpleado(emp,new AsesorInmobiliario("12345678","C","D","test","123")))&&s.buscarEmpleado("12345678").getNombres().equals("C"));
        comprobar("RF01 delete employee",s.eliminarEmpleado("12345678"));
        rejected("RF01 cannot delete current account",()->s.eliminarEmpleado("10000001"));
        Proyecto p=s.buscarProyecto("PRJ-01"),p2=s.buscarProyecto("PRJ-02");
        Proyecto tmp=new Proyecto("TMP","Test Proyecto","Dirección","Surco",1,2,Fecha.hoy().sumarAnios(2).toString());
        comprobar("RF02 create project",ok(s.registrarProyecto(tmp)));
        comprobar("RF02 modify dimensions",ok(s.guardarProyecto(tmp,new Proyecto("TMP","Modificado","Dirección","Surco",3,4,Fecha.hoy().sumarAnios(2).toString())))&&tmp.getCantidadTorres()==3&&tmp.getPartidaAvance().length==3);
        UnidadInmobiliaria test=new Flat("T1","C",3,80,0,2,"Exterior",1000);
        comprobar("RF02 add unit",ok(s.guardarUnidad(tmp,null,test)));
        comprobar("RF02 invalid tower",!ok(s.guardarUnidad(tmp,null,new Flat("X","D",2,80,0,2,"Exterior",1000))));
        comprobar("RF02 duplicate unit",!ok(s.guardarUnidad(tmp,null,new Flat("T1","C",2,80,0,2,"Exterior",1000))));
        comprobar("RF02 edit unit type",ok(s.guardarUnidad(tmp,test,new Duplex("T1","C",3,80,20,2,"Exterior",1000)))&&tmp.buscarUnidad("T1") instanceof Duplex);
        comprobar("RF02 delete unit",s.eliminarUnidad(tmp,"T1"));
        comprobar("RF02 delete project",s.eliminarProyecto("TMP"));
        comprobar("RF02 flat floor surcharge",equal(p.buscarUnidad("A-502").calcularPrecioFinal(),566370));
        comprobar("RF02 duplex terrace at 50%",equal(new Duplex("X","A",1,100,20,2,"Exterior",1000).calcularPrecioFinal(),110000));
        comprobar("RF02 penthouse premium",equal(new Penthouse("X","A",1,100,20,2,"Exterior",1000).calcularPrecioFinal(),125440));
        Adicional a=s.buscarAdicional("ADD-01");
        comprobar("RF04 add-on create",ok(s.registrarAdicional(new Adicional("X","PRJ-01","Test",100,2))));
        comprobar("RF04 add-on edit",ok(s.guardarAdicional(s.buscarAdicional("X"),new Adicional("X","PRJ-01","Modificado",200,3)))&&s.buscarAdicional("X").getPrecio()==200);
        comprobar("RF04 add-on delete",s.eliminarAdicional("X"));
        PaquetePromocional pack=s.buscarPaquete("PCK-01");
        comprobar("RF04 fixed package price",pack.calcularPrecioFinal()==58000);
        PaquetePromocional temp=new PaquetePromocional("X","PRJ-01","Test",1000);temp.addComponent(a);temp.addComponent(a);
        comprobar("RF04 package creation with quantity two",ok(s.registrarPaquete(temp)));
        PaquetePromocional changed=new PaquetePromocional("X","PRJ-01","Modificado",900);changed.addComponent(a);
        comprobar("RF04 package edit",ok(s.guardarPaquete(temp,changed))&&s.buscarPaquete("X").getPromocionalPrecio()==900);
        comprobar("RF04 package delete",s.eliminarPaquete("X"));
        PaquetePromocional foreign=new PaquetePromocional("BAD","PRJ-02","Bad",1000);foreign.addComponent(a);
        comprobar("RF04 cross-project component rejected",!ok(s.registrarPaquete(foreign)));
        a.setDisponibleStock(1);
        s.autenticar("asesor","123");
        comprobar("RF09 advisor cannot register employees",!ok(s.registrarEmpleado(new Administrador("12345678","A","B","x","123"))));
        Cliente c=s.buscarCliente("42345678");
        comprobar("RF03 duplicate DNI",!ok(s.registrarCliente(c)));
        comprobar("RF03 required spouse",!ok(s.registrarCliente(new ClienteContado("12345678","A","B","Casado","","999999999","a@b.pe",1000))));
        Cliente newC=new ClienteContado("12345678","A","B","Soltero","","999999999","a@b.pe",1000);
        comprobar("RF03 create customer",ok(s.registrarCliente(newC)));
        comprobar("RF03 edit customer",ok(s.guardarCliente(newC,new ClienteContado("12345678","C","D","Soltero","","999999999","a@b.pe",2000))));
        comprobar("RF03 delete customer",s.eliminarCliente("12345678"));
        comprobar("RF03 discount and bonus",equal(s.getClientes()[0].calcularDescuentoOBono(100000),5000)&&s.getClientes()[2].calcularDescuentoOBono(400000)==25700&&s.getClientes()[2].calcularDescuentoOBono(500000)==0);
        UnidadInmobiliaria u=p.buscarUnidad("A-101");
        comprobar("RF05 combined stock rejects duplicate add-on",!ok(reserve(s,p,u,c,new Adicional[]{a,a},null,500000,12,5000,"Boleta","",""))&&a.getStockDisponible()==1);
        comprobar("RF05 combined stock rejects package plus same add-on",!ok(reserve(s,p,u,c,new Adicional[]{a},pack,500000,12,5000,"Boleta","",""))&&a.getStockDisponible()==1);
        comprobar("RF05 cross-project add-on rejected",!ok(reserve(s,p2,p2.buscarUnidad("A-101"),c,new Adicional[]{a},null,350000,12,5000,"Boleta","","")));
        comprobar("RF05 invalid count",!ok(reserve(s,p,u,c,new Adicional[0],null,450000,0,5000,"Boleta","","")));
        comprobar("RF05 insufficient initial",!ok(reserve(s,p,u,c,new Adicional[0],null,1000,12,500,"Boleta","","")));
        comprobar("RF05 unaffordable monthly installment",!ok(reserve(s,p,u,c,new Adicional[0],null,60000,1,5000,"Boleta","","")));
        comprobar("RF07 invalid RUC",!ok(reserve(s,p,u,c,new Adicional[0],null,450000,12,5000,"Factura","abcdefghijk","Empresa")));
        comprobar("RF07 missing legal name",!ok(reserve(s,p,u,c,new Adicional[0],null,450000,12,5000,"Factura","20123456789","")));
        comprobar("RF05 valid reservation",ok(reserve(s,p,u,c,new Adicional[]{a},null,450000,12,5000,"Boleta","",c.getNombreCompleto())));
        Venta v=s.getVentas()[0];
        comprobar("RF05 unit and stock updated",u.getEstado().equals("Separada")&&a.getStockDisponible()==0);
        comprobar("RF07 reservation receipt IGV",equal(v.getComprobantes()[0].getIgv(),450));
        comprobar("RF05 double reservation rejected",!ok(reserve(s,p,u,c,new Adicional[0],null,450000,12,5000,"Boleta","","")));
        rejected("RF06 no installment payment before signing",()->s.pagarCuota(v,1,"Boleta","",""));
        comprobar("RF06 contract signed",s.firmarContrato(v,"Boleta","",c.getNombreCompleto())!=null&&v.getEstadoVenta().equals("Contrato Firmado")&&u.getEstado().equals("Vendida"));
        s.actualizarEstados(Fecha.hoy().sumarMeses(4).sumarDias(1));
        comprobar("RF06 automatic delinquency by dates",v.getEstadoVenta().equals("En Morosidad")&&v.contarCuotasVencidas()>=3&&v.getInteresMoratorioTotal()>0);
        s.actualizarEstadosActuales();
        for(int i=1;i<=v.getCantidadCuotas();i++)if(!v.getCronograma()[i-1].estaPagada())s.pagarCuota(v,i,"Boleta","",c.getNombreCompleto());
        rejected("RF06 duplicate installment blocked",()->s.pagarCuota(v,1,"Boleta","",""));
        comprobar("RF06 bank receipt recorded",s.registrarBancoDesembolso(v,"Factura","20123456789","Banco de prueba")!=null&&v.getDesembolsoBanco()>0);
        rejected("RF06 repeated bank disbursement blocked",()->s.registrarBancoDesembolso(v,"Boleta","",""));
        comprobar("RF07 balance reconciles",v.getSaldoPendiente()==0&&equal(v.getCapitalPagado(),v.getPrecioTotalVenta()));
        s.autenticar("ing","123");
        rejected("RF06 engineer cannot access other project",()->s.registrarAvance(p2,0,100,100,100,100));
        rejected("RF06 invalid progress 120%",()->s.registrarAvance(p,0,120,100,100,100));
        rejected("RF06 delivery before complete",()->s.entregar(v));
        s.registrarAvance(p,0,100,100,100,100);
        comprobar("RF06 delivery at 100% and no debt",p.calcularAvancePonderadoTorre(0)==100);
        s.entregar(v);comprobar("RF06 final delivery",v.getEstadoVenta().equals("Entregada")&&u.getEstado().equals("Entregada"));
        s.registrarGarantiaObservacion(v,"Inspección de puerta");comprobar("RF06 issue open",v.garantiaDatos().contains("[Abierta]"));
        s.cerrarGarantiaObservacion(v,1);comprobar("RF06 issue closed",v.garantiaDatos().contains("[Cerrada]"));
        s.autenticar("asesor","123");rejected("RF06 delivered contract immutable",()->s.firmarContrato(v,"Boleta","",""));
        s.autenticar("admin","123");s.guardarAdicional(a,new Adicional("ADD-01","PRJ-01","Estacionamiento",35000,3));
        s.autenticar("asesor","123");UnidadInmobiliaria u2=p.buscarUnidad("B-201");
        comprobar("RF05 second reservation",ok(reserve(s,p,u2,c,new Adicional[]{a},pack,500000,12,5000,"Boleta","","")));
        Venta v2=s.getVentas()[1];int stock=a.getStockDisponible();
        s.actualizarEstados(Fecha.hoy().sumarDias(15));
        comprobar("RF06 expiry returns combined stock once",v2.getEstadoVenta().equals("Desistida")&&u2.getEstado().equals("Disponible")&&a.getStockDisponible()==stock+2);
        s.actualizarEstados(Fecha.hoy().sumarDias(16));comprobar("RF06 stock not restored twice",a.getStockDisponible()==stock+2);
        rejected("RF06 cancelled sale cannot sign",()->s.firmarContrato(v2,"Boleta","",""));
        // Casos límite de la clase Fecha y conciliación de ingresos.
        comprobar("Fecha: febrero bisiesto", new Fecha(28,2,2024).sumarDias(1).toString().equals("2024-02-29"));
        comprobar("Fecha: febrero no bisiesto", new Fecha(28,2,2025).sumarDias(1).toString().equals("2025-03-01"));
        comprobar("Fecha: cambio de año", new Fecha(31,12,2026).sumarDias(1).toString().equals("2027-01-01"));
        comprobar("Fecha: fin de mes", new Fecha(31,1,2024).sumarMeses(1).toString().equals("2024-02-29"));
        comprobar("Fecha: resta de meses", new Fecha(31,3,2025).sumarMeses(-1).toString().equals("2025-02-28"));
        comprobar("Fecha: diferencia de días", new Fecha(1,3,2024).diasDesde(new Fecha(28,2,2024))==2);
        comprobar("Fecha: diferencia negativa", new Fecha(28,2,2024).diasDesde(new Fecha(1,3,2024))==-2);
        rejected("Fecha: 29 de febrero inválido", ()->Fecha.desdeTexto("2025-02-29"));
        rejected("Fecha: formato inválido", ()->Fecha.desdeTexto("30/11/2026"));
        comprobar("RF06 saldo desistido cero",v2.getSaldoPendiente()==0);
        comprobar("RF06 historial de vencimiento con fecha evaluada", v2.getHistorialEstados().contains(Fecha.hoy().sumarDias(15).toString()));
        CuotaPago cuotaPrueba=new CuotaPago(1,"2024-02-28",1000);
        cuotaPrueba.actualizarMora(new Fecha(1,3,2024));
        comprobar("RF06 mora cruza febrero bisiesto", cuotaPrueba.getDiasAtraso()==2 && equal(cuotaPrueba.getInteresMoratorio(),2));
        rejected("RF09 asesor no consulta reporte gerencial",()->s.calcularIngresos(p,Fecha.hoy(),Fecha.hoy()));
        s.autenticar("admin","123");
        double[] ingreso=s.calcularIngresos(p,Fecha.hoy(),Fecha.hoy());
        double esperado=0;
        for(int i=0;i<s.getCantidadVentas();i++) {
            Venta venta=s.getVentas()[i];
            for(int j=0;j<venta.getCantidadComprobantes();j++) esperado+=venta.getComprobantes()[j].getTotalMonto();
        }
        double suma=0; for(int i=0;i<ingreso.length;i++) suma+=ingreso[i];
        comprobar("RF08 ingresos por proyecto y fecha inclusiva",equal(suma,esperado)&&ingreso[1]>0&&ingreso[2]>0&&ingreso[4]>0);
        double[] vacio=s.calcularIngresos(p,Fecha.hoy().sumarDias(1),Fecha.hoy().sumarDias(2));
        comprobar("RF08 rango sin ingresos",vacio[0]+vacio[1]+vacio[2]+vacio[3]+vacio[4]==0);
        rejected("RF08 rango invertido",()->s.calcularIngresos(p,Fecha.hoy(),Fecha.hoy().sumarDias(-1)));
        s.autenticar("asesor","123");
        // La cuota neta de S/ 4000 es menor a 4200, pero con IGV excede ese límite.
        UnidadInmobiliaria unidadPrueba=p2.buscarUnidad("A-101");
        double inicialPrueba=unidadPrueba.calcularPrecioFinal()-160000;
        comprobar("RF05 capacidad de pago incluye IGV", !ok(reserve(s,p2,unidadPrueba,c,new Adicional[0],null,inicialPrueba,12,5000,"Boleta","",c.getNombreCompleto())) && unidadPrueba.getEstado().equals("Disponible"));
        System.out.println("TOTAL: "+aprobadas+" comprobaciones aprobadas.");
    }
}
