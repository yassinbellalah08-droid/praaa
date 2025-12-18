import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class pro extends JFrame implements ActionListener {

    JRadioButton sins = new JRadioButton("s'inscrire");
    JRadioButton sec = new JRadioButton("se connecter");
    JButton boi1 = new JButton("OK");
    JButton bai1 = new JButton("Annuler");

    Inscription inscription = new Inscription();
    Connexion connexion = new Connexion();

    public pro() {
        super("Bienvenue");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        ButtonGroup group = new ButtonGroup();
        group.add(sins);
        group.add(sec);

        JPanel radio1Panel = new JPanel();
        radio1Panel.add(sins);

        JPanel radio2Panel = new JPanel();
        radio2Panel.add(sec);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(boi1);
        buttonPanel.add(bai1);

        boi1.addActionListener(this);
        bai1.addActionListener(this);

        mainPanel.add(radio1Panel);
        mainPanel.add(radio2Panel);
        mainPanel.add(buttonPanel);

        setContentPane(mainPanel);
    }

     public static void main(String[] args) {
        new pro().setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == boi1) {
            if (sins.isSelected()) {
                setVisible(false);
                inscription.setVisible(true);
            } else if (sec.isSelected()) {
                setVisible(false);
                connexion.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une option");
            }
        } else if (e.getSource() == bai1) {
            dispose();
        }
    }

    // ===================== INSCRIPTION =====================
class Inscription extends JFrame implements ActionListener {
        JLabel ln=new JLabel("Nom");
        JTextField tn=new JTextField(20);
        JLabel lpr=new JLabel("Prenom");
        JTextField tpr=new JTextField(20);
        JLabel lemail=new JLabel("Email");
        JTextField temail=new JTextField(20);
        JLabel lpass=new JLabel("Password");
        JTextField tpass=new JTextField(20);
        JLabel lclub=new JLabel("Club");
        JComboBox<String> clubBox;

        JButton boi2 = new JButton("OK");
        JButton bai2 = new JButton("Annuler");

        Calendrier calendrier = new Calendrier();

        public Inscription() {
            super("Inscription");
            setSize(400, 300);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel mainPanel2 = new JPanel();
            mainPanel2.setLayout(new BoxLayout(mainPanel2, BoxLayout.Y_AXIS));

            JPanel NomPanel = new JPanel();
            NomPanel.add(ln);
            NomPanel.add(tn);

            JPanel PrenomPanel = new JPanel();
            PrenomPanel.add(lpr);
            PrenomPanel.add(tpr);

            JPanel EmailPanel = new JPanel();
            EmailPanel.add(lemail);
            EmailPanel.add(temail);

            JPanel PassPanel = new JPanel();
            PassPanel.add(lpass);
            PassPanel.add(tpass);
            JPanel ClubPanel = new JPanel();
            clubBox = new JComboBox<>();
            clubBox.addItem("Choisir un club");
            clubBox.addItem("Microsoft"); 
            clubBox.addItem("Informatique"); 
            clubBox.addItem("Sport");  
            clubBox.addItem("Robotique"); 

            clubBox.setSelectedIndex(0);


            ClubPanel.add(lclub);
            ClubPanel.add(clubBox);

            JPanel buttonPanel2 = new JPanel();
            buttonPanel2.add(boi2);
            buttonPanel2.add(bai2);

            boi2.addActionListener(this);
            bai2.addActionListener(this);

            mainPanel2.add(NomPanel);
            mainPanel2.add(PrenomPanel);
            mainPanel2.add(EmailPanel);
            mainPanel2.add(PassPanel);
            mainPanel2.add(ClubPanel);
            mainPanel2.add(buttonPanel2);

            setContentPane(mainPanel2);
        }
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == boi2) {

            String nom = tn.getText().trim();
            String prenom = tpr.getText().trim();
            String email = temail.getText().trim();
            String password = tpass.getText();
            String club = (String) clubBox.getSelectedItem();

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Veuillez remplir tous les champs","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!nom.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(this,"Le nom ne doit pas contenir de chiffres","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!prenom.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(this,"Le prénom ne doit pas contenir de chiffres","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                JOptionPane.showMessageDialog(this,"Email invalide (ex: nom@domaine.com)","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(this,"Le mot de passe doit contenir au moins 8 caractères","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (clubBox.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this,"Veuillez choisir un club","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }
            UserDAO.insertUser(nom, prenom, email, password, club);
            JOptionPane.showMessageDialog(this, "Inscription réussie !");
            this.setVisible(false);       
            connexion.choix.setVisible(true);   

        } else if (e.getSource() == bai2) {
            dispose();
        }
    }
}

    // ===================== CONNEXION =====================
   class Connexion extends JFrame implements ActionListener  {
    JLabel lu=new JLabel("User ");
    JTextField tu=new JTextField(20);
    JLabel lpw=new JLabel("Password ");
    JTextField tpw=new JTextField(20);
    JButton boi3 = new JButton("OK");
    JButton bai3 = new JButton("Annuler");

    Choix choix ;

    public static int loggedUserId = -1;

    public Connexion() {
        super("Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel3 = new JPanel();
        mainPanel3.setLayout(new BoxLayout(mainPanel3, BoxLayout.Y_AXIS));
        
        JPanel UserPanel = new JPanel();
        UserPanel.add(lu);
        UserPanel.add(tu);

        JPanel PassPanel = new JPanel();
        PassPanel.add(lpw);
        PassPanel.add(tpw);

        JPanel buttonPanel3 = new JPanel();
        buttonPanel3.add(boi3);
        buttonPanel3.add(bai3);

        boi3.addActionListener(this);
        bai3.addActionListener(this);

        mainPanel3.add(UserPanel);
        mainPanel3.add(PassPanel);
        mainPanel3.add(buttonPanel3);

        setContentPane(mainPanel3);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == boi3) {

            String userEmail = tu.getText().trim();
            String password = tpw.getText();

            if (userEmail.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Veuillez remplir tous les champs","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!userEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                JOptionPane.showMessageDialog(this,"Email invalide (ex: nom@domaine.com)","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(this,"Le mot de passe doit contenir au moins 8 caractères","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            int userId = UserDAO.getUserId(userEmail, password);
            if (userId != -1) {
                loggedUserId = userId;
                choix = new Choix(this); // pass the current Connexion instance
                setVisible(false);
                choix.setVisible(true);

            } else {
                JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect", "Erreur", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == bai3) {
            dispose();
        }
    }
}

    // ===================== CHOIX =====================
    class Choix extends JFrame implements ActionListener{
        JRadioButton cu = new JRadioButton("Voir Users");
        JRadioButton adda = new JRadioButton("Ajout Activities");
        JRadioButton cc = new JRadioButton("Voir Calendrier");
        JButton boi5 = new JButton("OK");
        JButton bai5 = new JButton("Annuler");

        User user=new User();
        AddAct addact=new AddAct();
        Connexion connexion;
        public Choix(Connexion connexion) {
            super("Choix");
            setSize(400, 300);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            
            this.connexion = connexion;

            user = new User();
            addact = new AddAct(connexion);

            JPanel mainPanel5 = new JPanel();
            mainPanel5.setLayout(new BoxLayout(mainPanel5, BoxLayout.Y_AXIS));

            ButtonGroup group = new ButtonGroup();
            group.add(cu);
            group.add(adda);
            group.add(cc);

            JPanel CUser = new JPanel();
            CUser.add(cu);

            JPanel AddActivity = new JPanel();
            AddActivity.add(adda);

            JPanel CC = new JPanel();
            CC.add(cc);

            JPanel buttonPanel5 = new JPanel();
            buttonPanel5.add(boi5);
            buttonPanel5.add(bai5);

            boi5.addActionListener(this);
            bai5.addActionListener(this);

            mainPanel5.add(CUser);
            mainPanel5.add(AddActivity);
            mainPanel5.add(CC);
            mainPanel5.add(buttonPanel5);

            setContentPane(mainPanel5);
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == boi5) {
                if (cu.isSelected()) {
                    setVisible(false);
                    user.setVisible(true);
                } else if (adda.isSelected()) {
                    setVisible(false);
                    addact.setVisible(true);
                } else if (cc.isSelected()) {
                    setVisible(false);
                    inscription.calendrier.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Veuillez sélectionner une option");
                }
            } else if (e.getSource() == bai5) {
                dispose();
            }
        }
    }

  // ===================== CALENDRIER =====================
class Calendrier extends JFrame implements ActionListener {

    JButton boi4 = new JButton("OK");
    JButton bai4 = new JButton("Back");
    JTable table;

    public Calendrier() {
        super("Calendrier");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel4 = new JPanel();
        mainPanel4.setLayout(new BoxLayout(mainPanel4, BoxLayout.Y_AXIS));

        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.Y_AXIS));

        String[] columns = { "Événement", "Type", "Date" };
        // Load activities from database
        Object[][] data = ActivityDAO.getAllActivities();

        DefaultTableModel model = new DefaultTableModel(data, columns);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        tablePanel.add(scrollPane);

        JPanel buttonPanel4 = new JPanel();
        buttonPanel4.add(boi4);
        buttonPanel4.add(bai4);

        boi4.addActionListener(this);
        bai4.addActionListener(this);

        mainPanel4.add(tablePanel);
        mainPanel4.add(buttonPanel4);

        setContentPane(mainPanel4);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == boi4) {
            JOptionPane.showMessageDialog(this, "Total activities: " + table.getRowCount());
        } else if (e.getSource() == bai4) {
            setVisible(false);
            connexion.choix.setVisible(true);
        }
    }
}

   // ===================== USER =====================
class User extends JFrame implements ActionListener {
    JTable table;
    JButton boi6 = new JButton("OK");
    JButton bbi6 = new JButton("Back");

    public User() {
        setTitle("Users");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel6 = new JPanel();
        mainPanel6.setLayout(new BoxLayout(mainPanel6, BoxLayout.Y_AXIS));

        JPanel tablePanel = new JPanel(new BorderLayout());

        // Load data from database
        Object[][] data = UserDAO.getAllUsers();
        String[] columns = {"ID", "Nom", "Prenom", "Email"};

        table = new JTable(data, columns);
        JScrollPane sp = new JScrollPane(table);

        tablePanel.add(sp, BorderLayout.CENTER);

        JPanel buttonPanel6 = new JPanel();
        buttonPanel6.add(boi6);
        buttonPanel6.add(bbi6);

        boi6.addActionListener(this);
        bbi6.addActionListener(this);

        mainPanel6.add(tablePanel);
        mainPanel6.add(buttonPanel6);

        setContentPane(mainPanel6);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == boi6) {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a user first");
            } else {
                JOptionPane.showMessageDialog(this, "Selected user: " + table.getValueAt(row, 1));
            }
        }

        if (e.getSource() == bbi6) {
            setVisible(false);
            connexion.choix.setVisible(true);
        }
    }
}

    // ===================== ADD ACTIVITY =====================
   class AddAct extends JFrame implements ActionListener {
    JLabel la=new JLabel("Activity");
    JTextField ta=new JTextField(20);
    JLabel lt=new JLabel("Type");
    JTextField tt=new JTextField(20);
    JLabel ld=new JLabel("Date");
    JTextField td=new JTextField(20);
    JButton boi7 = new JButton("OK");
    JButton bai7 = new JButton("Back");

    Connexion connexion;

    public AddAct(Connexion connexion) {
        this.connexion = connexion; // save it
        initializeUI(); // call method to setup UI
    }

    // default constructor (optional, if you still want it)
    public AddAct() {
        initializeUI();
    }

    private void initializeUI() {
        super.setTitle("Add Activity");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel7 = new JPanel();
        mainPanel7.setLayout(new BoxLayout(mainPanel7, BoxLayout.Y_AXIS));

        JPanel acttPanel = new JPanel();
        acttPanel.add(la);
        acttPanel.add(ta);

        JPanel typePanel = new JPanel();
        typePanel.add(lt);
        typePanel.add(tt);

        JPanel DatePanel = new JPanel();
        DatePanel.add(ld);
        DatePanel.add(td);

        JPanel buttonPanel2 = new JPanel();
        buttonPanel2.add(boi7);
        buttonPanel2.add(bai7);

        boi7.addActionListener(this);
        bai7.addActionListener(this);

        mainPanel7.add(acttPanel);
        mainPanel7.add(typePanel);
        mainPanel7.add(DatePanel);
        mainPanel7.add(buttonPanel2);

        setContentPane(mainPanel7);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == boi7) {
            String activity = ta.getText().trim();
            String type = tt.getText().trim();
            String dateStr = td.getText().trim();

            if (activity.isEmpty() || type.isEmpty() || dateStr.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Tous les champs doivent être remplis","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!dateStr.matches("\\d{2}-\\d{2}-\\d{4}")) {
                JOptionPane.showMessageDialog(this,"Date invalide (format attendu : DD-MM-YYYY)","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MM-yyyy");
                sdf.setLenient(false);
                java.util.Date activityDate = sdf.parse(dateStr);

                java.util.Date today = new java.util.Date();
                if (!activityDate.after(today)) {
                    JOptionPane.showMessageDialog(this,"La date doit être après aujourd'hui","Erreur",JOptionPane.ERROR_MESSAGE);
                    return;
                }

            } catch (java.text.ParseException ex) {
                JOptionPane.showMessageDialog(this,"Date invalide (jour ou mois incorrect)","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            int currentUserId = Connexion.loggedUserId;
            if (currentUserId == -1) {
                JOptionPane.showMessageDialog(this,"Erreur : aucun utilisateur connecté","Erreur",JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                java.text.SimpleDateFormat inputFormat = new java.text.SimpleDateFormat("dd-MM-yyyy");
                java.text.SimpleDateFormat dbFormat = new java.text.SimpleDateFormat("yyyy-MM-dd");
                java.util.Date activityDate = inputFormat.parse(dateStr);
                String mysqlDateStr = dbFormat.format(activityDate);

                ActivityDAO.insertActivity(activity, type, mysqlDateStr, currentUserId);

                JOptionPane.showMessageDialog(this,"Activité ajoutée avec succès !");
            } catch (java.text.ParseException ex) {
                JOptionPane.showMessageDialog(this,"Date invalide","Erreur",JOptionPane.ERROR_MESSAGE);
            }
            
        }

        if (e.getSource() == bai7) {
            setVisible(false);
            if (connexion != null) {
                connexion.choix.setVisible(true);
            }
        }
    }
}
}