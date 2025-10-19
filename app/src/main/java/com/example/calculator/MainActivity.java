package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import java.lang.Math;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText et;
    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn0 ,btnplus, btnminus, btnmultiply,  btndiv, btndot, btnequal, btnac, btndelete, btnrand;
    Button btnsin, btncos, btntan, btne, btnpi, btnrad, btnperc, btnfactorial, btnln, btnlogbase10, btncube, btncubeRoot, btnsinh, btncosh, btntanh, btnsqr, btnsrqroot;
    float val1, val2;

    Button btnlb, btnrb, btnxy, btnex, btn10x, btn1byx,  btnxrooty;
    boolean add, sub, mul, div, fact;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn1 = findViewById(R.id.button1);
        btn2 = findViewById(R.id.button2);
        btn3 = findViewById(R.id.button3);
        btn4 = findViewById(R.id.button4);
        btn5 = findViewById(R.id.button5);
        btn6 = findViewById(R.id.button6);
        btn7 = findViewById(R.id.button7);
        btn8 = findViewById(R.id.button8);
        btn9 = findViewById(R.id.button9);
        btn0 = findViewById(R.id.button0);
        btnplus = findViewById(R.id.buttonplus);
        btnminus = findViewById(R.id.buttonsub);
        btnmultiply = findViewById(R.id.buttonmultiply);
        btndiv = findViewById(R.id.buttondivide);
        btndot = findViewById(R.id.buttondot);
        btnequal = findViewById(R.id.buttonequal);
        et = findViewById(R.id.editText);
        btnac = findViewById(R.id.buttonAC);
        btndelete = findViewById(R.id.buttoncut);
        btnsin = findViewById(R.id.buttonsin);
        btncos = findViewById(R.id.buttoncos);
        btntan = findViewById(R.id.buttontan);
        btne = findViewById(R.id.buttone);
        btnrand= findViewById(R.id.buttonrand);
        btnpi = findViewById(R.id.buttonpie);
        btnrad = findViewById(R.id.buttonrad);
        btnperc = findViewById(R.id.buttonperc);
        btnfactorial = findViewById(R.id.buttonfactorial);
        btnln= findViewById(R.id.buttonnlog);
        btnlogbase10 = findViewById(R.id.buttonLogbase10);
        btncube = findViewById(R.id.buttoncube);
        btncubeRoot = findViewById(R.id.buttoncuberoot);
        btnsinh= findViewById(R.id.buttonsinh);
        btncosh = findViewById(R.id.buttoncosh);
        btntanh = findViewById(R.id.buttontanh);
        btnsqr = findViewById(R.id.buttonsqr);
        btnsrqroot= findViewById(R.id.buttonsqrroot);

        btnlb = findViewById(R.id.buttonlb);
        btnrb = findViewById(R.id.buttonrb);
        btnex = findViewById(R.id.buttonex);
        btn10x = findViewById(R.id.button10x);
        btn1byx = findViewById(R.id.button1byx);
        btnxrooty = findViewById(R.id.buttonxrooty);
        btnxy = findViewById(R.id.buttonxy);






        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "0");
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "1");
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "2");
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "3");
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "4");
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "5");
            }
        });

        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "6");
            }
        });

        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "7");
            }
        });

        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "8");
            }
        });


        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + "9");
            }
        });

        btnperc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                val1 = Float.parseFloat(et.getText()+"");
                et.setText(String.valueOf(val1/100));
            }
        });

        btndot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(et.getText() + ".");
            }
        });

        btnplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                val1 = Float.parseFloat(et.getText()+"");
                add = true;
                et.setText(et.getText()+"+");
            }
        });
        btnminus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                val1 = Float.parseFloat(et.getText()+"");
                sub = true;
                et.setText(et.getText()+"-");
            }
            });
        btnmultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                val1 = Float.parseFloat(et.getText()+"");
                mul = true;
                et.setText(et.getText()+"x");
            }
        });
        btndiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                val1 = Float.parseFloat(et.getText()+"");
                div = true;
                et.setText(et.getText()+"/");
            }
        });

        btnac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("");
                val1 = 0;
                val2 = 0;
            }
        });
        btndelete.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view) {
                String str = et.getText().toString();
                if (str.length() > 0) {
                    et.setText(str.substring(0, str.length() - 1));
                } else {
                    et.setText("");
                }
            }
        });
        btnrand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(String.valueOf(Math.random()));
            }
        });
        btnsin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("sin");
            }
        });
        btncos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("cos");
            }
        });


        btntan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("tan");
            }
        });

        btne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("e");
            }
        });

        btnsinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("sinh");
            }
        });

        btncosh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("cosh");
            }
        });

        btntanh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("tanh");
            }
        });

        btnsqr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("sqr");
            }
        });

        btncube.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("cube");
            }
        });

        btncubeRoot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("cbrt");
            }
        });

        btnsrqroot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("sqrt");
            }
        });

        btnln.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("ln");
            }
        });

        btnlogbase10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("log");
            }
        });


        btnpi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText(String.valueOf(Math.PI));
            }
        });
        btnfactorial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                val1 = Float.parseFloat(et.getText() + "");

                if(val1 < 0 || val1 != (int)val1) {
                    et.setText("Undefined");
                    fact = false;
                } else {
                    fact = true;
                    et.setText((int)val1 + "!");
                }
            }
        });

        btnlb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.append("(");
            }
        });

        btnrb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.append(")");
            }
        });

        btn10x.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("10^");
            }
        });

        btn1byx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("1/");
            }
        });

        btnxy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.append("^");
            }
        });

        btnxrooty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.append("√");
            }
        });
        btnex.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et.setText("e^");
            }
        });


        btnequal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String exp = et.getText().toString();

                try {
                    exp = exp.replace("(", "").replace(")", "");

                    if (exp.startsWith("10^")) {
                        float val = Float.parseFloat(exp.replace("10^", ""));
                        et.setText(String.valueOf((float) Math.pow(10, val)));
                    }

                    else if (exp.startsWith("1/")) {
                        float val = Float.parseFloat(exp.replace("1/", ""));
                        if (val == 0)
                            et.setText("Error");
                        else
                            et.setText(String.valueOf(1 / val));
                    }

                    else if (exp.contains("^")) {
                        String[] parts = exp.split("\\^");
                        float base = Float.parseFloat(parts[0]);
                        float power = Float.parseFloat(parts[1]);
                        et.setText(String.valueOf((float) Math.pow(base, power)));
                    }
                    else if (exp.contains("√")) {
                        String[] parts = exp.split("√");
                        float base = Float.parseFloat(parts[0]);
                        float root = Float.parseFloat(parts[1]);
                        et.setText(String.valueOf((float) Math.pow(base, 1.0f / root)));
                    }

                    else if (exp.contains("+")) {
                        String[] parts = exp.split("\\+");
                        float val1 = Float.parseFloat(parts[0]);
                        float val2 = Float.parseFloat(parts[1]);
                        et.setText(String.valueOf(val1 + val2));
                    }
                    else if (exp.contains("-")) {
                        String[] parts = exp.split("-");
                        float val1 = Float.parseFloat(parts[0]);
                        float val2 = Float.parseFloat(parts[1]);
                        et.setText(String.valueOf(val1 - val2));
                    }
                    else if (exp.contains("x") || exp.contains("*")) {
                        String[] parts = exp.split("x|\\*");
                        float val1 = Float.parseFloat(parts[0]);
                        float val2 = Float.parseFloat(parts[1]);
                        et.setText(String.valueOf(val1 * val2));
                    }
                    else if (exp.contains("/")) {
                        String[] parts = exp.split("/");
                        float val1 = Float.parseFloat(parts[0]);
                        float val2 = Float.parseFloat(parts[1]);

                        if (val2 == 0) {
                            et.setText("Error");
                        } else {
                            et.setText(String.valueOf(val1 / val2));
                        }
                    }
                    else if (exp.contains("%")) {
                        float val1 = Float.parseFloat(et.getText().toString());
                        float val2 = 100;
                        et.setText(String.valueOf(val1 / val2));
                    }

                    else if (exp.startsWith("e^")) {
                        float val = Float.parseFloat(exp.substring(2));
                        et.setText(String.valueOf((float) Math.exp(val)));
                    }

                    else if(fact == true) {
                        if(val1 < 0 || val1 != (int)val1) {
                            et.setText("Undefined");
                            fact = false;
                            return;
                        }

                        int n = (int)val1;
                        long facto = 1;
                        for(int i = 1; i <= n; i++) {
                            facto *= i;
                        }
                        et.setText(String.valueOf(facto));
                        fact = false;
                    }
                    if (exp.startsWith("sinh")) {
                        float val = Float.parseFloat(exp.replace("sinh", ""));
                        et.setText(String.valueOf((float) Math.sinh(val)));
                    }
                    else if (exp.startsWith("cosh")) {
                        float val = Float.parseFloat(exp.replace("cosh", ""));
                        et.setText(String.valueOf((float) Math.cosh(val)));
                    }
                    else if (exp.startsWith("tanh")) {
                        float val = Float.parseFloat(exp.replace("tanh", ""));
                        et.setText(String.valueOf((float) Math.tanh(val)));
                    }
                    else if (exp.startsWith("sqrt")) {
                        float val = Float.parseFloat(exp.replace("sqrt", ""));
                        et.setText(String.valueOf((float) Math.sqrt(val)));
                    }
                    else if (exp.startsWith("cbrt")) {
                        float val = Float.parseFloat(exp.replace("cbrt", ""));
                        et.setText(String.valueOf((float) Math.cbrt(val)));
                    }
                    else if (exp.startsWith("cube")) {
                        float val = Float.parseFloat(exp.replace("cube", ""));
                        et.setText(String.valueOf(val * val * val));
                    }
                    else if (exp.startsWith("sqr")) {
                        float val = Float.parseFloat(exp.replace("sqr", ""));
                        et.setText(String.valueOf(val * val));
                    }
                    else if (exp.startsWith("sin")) {
                        float val = Float.parseFloat(exp.replace("sin", ""));
                        et.setText(String.valueOf((float) Math.sin(Math.toRadians(val))));
                    }
                    else if (exp.startsWith("cos")) {
                        float val = Float.parseFloat(exp.replace("cos", ""));
                        et.setText(String.valueOf((float) Math.cos(Math.toRadians(val))));
                    }
                    else if (exp.startsWith("tan")) {
                        float val = Float.parseFloat(exp.replace("tan", ""));
                        et.setText(String.valueOf((float) Math.tan(Math.toRadians(val))));
                    }
                    else if (exp.startsWith("ln")) {
                        float val = Float.parseFloat(exp.replace("ln", ""));
                        et.setText(String.valueOf((float) Math.log(val)));
                    }
                    else if (exp.startsWith("log")) {
                        float val = Float.parseFloat(exp.replace("log", ""));
                        et.setText(String.valueOf((float) Math.log10(val)));
                    }
                    else if (exp.startsWith("e")) {
                        float val = Float.parseFloat(exp.replace("e", ""));
                        et.setText(String.valueOf((float) Math.exp(val)));
                    }
                } catch (Exception e) {
                    et.setText("Invalid");
                }
            }
        });


    }
}