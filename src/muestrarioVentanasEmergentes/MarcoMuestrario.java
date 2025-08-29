package muestrarioVentanasEmergentes;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Rectangle2D;
import java.util.Date;

import javax.swing.*;

public class MarcoMuestrario extends JFrame {
	public MarcoMuestrario() {
		setTitle("Muestrario de diálogos");
		setBounds(500,300,650,550);
		
		JPanel LaminaCuadricula= new JPanel();
		LaminaCuadricula.setLayout(new GridLayout(2,3));
		String[] primero= {"Mensaje","Confirmar", "Opción", "Entrada"};
		laminaTipo= new LaminaMuestrario("Tipo", primero);
		LaminaCuadricula.add(laminaTipo);
		add(LaminaCuadricula);
		//-----------------------------
		String[] segundo= {"ERROR_MESSAGE", "INFORMATION_MESSAGE", "WARNING_MESSAGE", "QUESTION_MESSAGE", "PLAIN_MESSAGE"};
		laminaTipoMensaje= new LaminaMuestrario("Tipo de Mensaje", segundo);
		LaminaCuadricula.add(laminaTipoMensaje);
		add(LaminaCuadricula);
		//--------------------------------
		String[] tercero= {"Cadena", "Icono", "Componente", "Otros", "Object[]"};
		laminaMensaje= new LaminaMuestrario("Mensaje", tercero);
		LaminaCuadricula.add(laminaMensaje);
		add(LaminaCuadricula);
		//------------------------------
		String[] cuarto= {"DEFAULT_OPTION", "YES_NO_OPTION", "YES_NO_CANCEL_OPTION", "OK_CANCEL_OPTION"};
		laminaConfirmar= new LaminaMuestrario("Confirmar", cuarto);
		LaminaCuadricula.add(laminaConfirmar);
		add(LaminaCuadricula);
		//------------------------------
		String[] quinto= {"String []", "Icon []", "Object []"};
		laminaOpcion= new LaminaMuestrario("Opción", quinto);
		LaminaCuadricula.add(laminaOpcion);
		add(LaminaCuadricula);
		//------------------------------
		String[] sexto= {"Campo de texto", "Combo"};
		laminaEntrada= new LaminaMuestrario("Entrada", sexto);
		LaminaCuadricula.add(laminaEntrada);
		add(LaminaCuadricula);
		
		setLayout(new BorderLayout());
		add(LaminaCuadricula, BorderLayout.CENTER);
		
		//construimos la lámina inferior
		JPanel laminaMostrar= new JPanel();
		botonMostrar=new JButton("Mostrar");
		botonMostrar.addActionListener(new AccionMostrar());
		laminaMostrar.add(botonMostrar);
		add(laminaMostrar, BorderLayout.SOUTH);
	}
	//------------------------------PROPORCIONA EL MENSAJE-----------------
	public Object dameMensaje() {
		String s= laminaMensaje.dameSeleccion();
		if (s.equals("Cadena")) {
			return cadenaMensaje;
		}else if(s.equals("Icono")) {
			return iconoMensaje;
		}else if(s.equals("Componente")) {
			return componenteMensaje;
		}else if(s.equals("Otros")) {
			return objetoMensaje;
		}else if(s.equals("Object[]")) {
			return new Object[] {cadenaMensaje,
					iconoMensaje, 
					componenteMensaje,
					objetoMensaje	
			};
		}else {
			return null;
		}
	}
	
	
	//-----------------PROPORCIONA LA OPCIÓN-----------------------
//	public int dameConfirmacion() {
//		String e= laminaConfirmar.dameSeleccion();
//		if(e.equals("DEFAULT_OPTION")) {
//			return -1;
//		}else if(e.equals("YES_NO_OPTION")) {
//			return 0;
//		}else if(e.equals("YES_NO_CANCEL_OPTION")) {
//			return 1;
//		}else if(e.equals("OK_CANCEL_OPTION")) {
//			return 2;
//		}else return 6;
//	}
	
	
	//-----------------PROPORCIONA LA SELECCIÓN -----------------------
	
	
	
	
	//-----------------PROPORCIONA LA ENTRADA---------------------
	
	
	
	
	
	//----PROPORCIONA EL TIPO ICONO Y NÚMERO DE BOTONES EN CONFIRMAR------
	
	public int dameTipo(LaminaMuestrario lamina) {
		String t= lamina.dameSeleccion();
		if (t.equals("ERROR_MESSAGE")|| t.equals("YES_NO_OPTION")) {
			return 0;
		}if (t.equals("INFORMATION_MESSAGE")|| t.equals("YES_NO_CANCEL_OPTION")) {
			return 1;
		}if (t.equals("WARNING_MESSAGE")|| t.equals("OK_CANCEL_OPTION")) {
			return 2;
		}if (t.equals("QUESTION_MESSAGE")) {
			return 3;
		}if (t.equals("PLAIN_MESSAGE")||t.equals("DEFAULT_OPTION")) {
			return -1;
		}else return 0;
	}
	//------------DAR OPCIONES A LA LÁMINA OPCIÓN----------------
	private Object[] dameOpciones(LaminaMuestrario lamina) {
		String s= lamina.dameSeleccion();
		if(s.equals("String []")) {
			return new String[] {"Amarillo", "Azul", "Rojo"};
		}else if(s.equals("Icon []")) {
			return new Object[] {new ImageIcon("src/MuestrarioVentanasEmergentes/imagenes/bolaAzul.gif"),
					new ImageIcon("src/MuestrarioVentanasEmergentes/imagenes/bolaRoja.gif"),
					new ImageIcon("src/MuestrarioVentanasEmergentes/imagenes/bolaAmarilla.gif")};
		}else if(s.equals("Object []")) {
			return new Object[] {cadenaMensaje,
					iconoMensaje,
					componenteMensaje,
					objetoMensaje
					
			};
		}
		else return null;
	}
	
	
	//---------------CLASE INTERNA QUE GESTIONA EVENTO BOTON MOSTRAR--------
	
	private class AccionMostrar implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
//			System.out.println(laminaTipo.dameSeleccion());
			
			if (laminaTipo.dameSeleccion().equals("Mensaje")) {
				JOptionPane.showMessageDialog(MarcoMuestrario.this , dameMensaje(), "Título", dameTipo(laminaTipoMensaje));		
			}else if (laminaTipo.dameSeleccion().equals("Confirmar")) {
				JOptionPane.showConfirmDialog(MarcoMuestrario.this,	 dameMensaje(), "Título", dameTipo(laminaConfirmar),dameTipo(laminaTipoMensaje));
			}else if (laminaTipo.dameSeleccion().equals("Entrada")) {
				if (laminaEntrada.dameSeleccion().equals("Campo de texto")) {
					JOptionPane.showInputDialog(MarcoMuestrario.this, "Campo de texto", "Título", dameTipo(laminaTipoMensaje));
				}else JOptionPane.showInputDialog(MarcoMuestrario.this, "Elige uno", "", dameTipo(laminaTipoMensaje), null, new String[] {"Azul","Amarillo","Rojo"}, "Amarillo");
				
			}else if(laminaTipo.dameSeleccion().equals("Opción")) {
				JOptionPane.showOptionDialog(MarcoMuestrario.this, dameMensaje(), "Título", 1, dameTipo(laminaTipoMensaje), null, dameOpciones(laminaOpcion), null);
			}
		}
	}
	//----------------------------------------------------------------
	//---------------- CAMPOS ENCAPSULADOS----------------------------
	private LaminaMuestrario laminaTipo,laminaTipoMensaje, laminaMensaje, laminaConfirmar, laminaOpcion,laminaEntrada;
	private JButton botonMostrar;
	private String cadenaMensaje="Cadena";
	private Icon iconoMensaje= new ImageIcon("src/MuestrarioVentanasEmergentes/imagenes/bolaAzul.gif");
	private Object objetoMensaje= new Date();
	private Component componenteMensaje= new LaminaEjemplo();

	
	
}

class LaminaEjemplo extends JPanel{
//	public LaminaEjemplo() {
//	setBackground(new Color(224,242,230));
//	}	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2=(Graphics2D)g;
		Rectangle2D rectangulo=new Rectangle2D.Double(0,0,getWidth(), getHeight());
		g2.setPaint(Color.YELLOW);
		g2.fill(rectangulo);
		
	}
}