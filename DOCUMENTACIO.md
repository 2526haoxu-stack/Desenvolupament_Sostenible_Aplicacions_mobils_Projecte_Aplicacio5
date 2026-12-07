# Cookly – Activitat 06: Menú i llistes

En aquesta activitat hem afegit a la nostra app de receptes, Cookly, hem afegit una pantalla inicial 
amb animació, un menú per anar d'una pantalla a una altra i llistes amb RecyclerView.

- **Fet per:** Hao Xu i Stanislav Kosyan
- **Vídeo:** [link](https://drive.google.com/file/d/1t0IGGeuvzpyFhg8I2SrFBqT0pbxe4qIu/view?usp=drive_link)

## 1. Pantalla inicial (splash)
Primer per fer l'animació vam crear una activity pròpia animacionActivity, i l'hem marcat com a "launcher" 
a l'androidManifest en lloc de MainActivity, per a que sigui la app interpreti aquesta com a punt d'entrada.

## 2. Menú de navegació

EL nostre MainActivity fa servir dos menus i cadascun d'aquells fa servir una tècnica diferent i ara els veurem:

  a. Toolbar i menú desplegable
Com que el tema de l'aplicació no té action bar pròpia vem fer servi una Toolbar al layout i el vam activar amb setSupportActionBar().
Després vam definir les opcions necessàries dins del main_appbar.xml i en la funció de onOptionsItemSelected vam fer que miri l'itemId i obri 
amb un intent la pantalla corresponent.
  b. Bottom Navigation Bar
Al principi definim les pestanyes dins dels bottom_nav_menu.xml i els posem en una etiqueta de BottomNavigationView.
Després li vam posar tot dins d'un FragmentContainerView quina actua quan es prem una pestanya amb la funció setOnItemSelectedListener fa un when sobre l'itemId i substitueix el fragment amb el escollit:

Per altre part vam fer que el fragment inicial només es carregui si savedInstanceState és null. Això fa que en cas de que es recrei l'activity per exemple girant la pantalla no es tornarà a afegir un segon fragment.

## 3. RecyclerView: Adapter, Holder i dades

### Llista de receptes (firstFragment)

Classe                  |      Què fa 
----------------------------------------------------------------------------------------------------------------------------
Receta                  |      És una data class amb les dades d'una recepta que conté: el nom, la descripció, si és vegana, si porta gluten, el seu país i la seva imatge. 
DataSourceRecetas       |      És l'objecte amb una llista de les receptes. 
Adapter                 |      Rep la llista i una funció onItemClick. A en onCreateViewHolder genera l'item.xml i a getItemCount retorna la mida de la llista i a onBindViewHolder passa cada recepta al holder. 
ViewHolder              |      Aquesta classe guarda les referències dins de les files de la vista per no haver-les de buscar a cada fila. Per altra part la funció mostrarReceta() les omple amb les dades i connecta el botó amb onItemClick. 

El RecycleView fa servir un grid layout manager de 2 columnes. Li vam passar el clic com a funció lambda a l'adapter, en lloc de programar-lo dins del holder, per a que sigui el fragment qui decideix què passarà quan premi el botó. 
En aquest cas mostra un toast amb el nom de la recepta.

## 4. Accessibilitat i usabilitat

Per millorar el codi i la seva part d'accessiblitat vam fer el següent:

- Vam posar descripcions a totes les imatges i botons de les finestres i afegir els textos a strings.xml.
- Vam posar el tema amb colors propis dins de values i values-night, per tenir mode clar i fosc.
- Vam posar mides de text en sp en comptes d'dp, per a que es respectin la mida de les lletres del sistema d'usuair.
- Hem posar al bottom menu una icona i text per a que s'entengui bé que fa cada cosa.
- Vam posar els colors i icones a colors.xml, themes.xml i al drawable.



<<<<<<< HEAD
<br>
<br>
<br>
<br>





# Cookly – Activitat 07.2: Filtres, ViewModel i Gestió de Llistes

En aquesta activitat el que hem fet és millorar nostra app aplicant l'arquitectura MVVM per separar la lògica de dades de la vista afegint un sistema de filtratge multicriteri en temps real, un menú contextual per eliminar receptes favorits tant com per amics, també per les receptes vam fer una pestanya sincronitzada entre fragments on es veuen els receptes favorits.

- **Fet per:** Hao Xu i Stanislav Kosyan
- **Vídeo:** [link](https://drive.google.com/file/d/1FZV4zTGxefeIwYzli_O0MeIdDVpHuB3O/view?usp=sharing)

## 1. Arquitectura MVVM i ViewModel

Per no barrejar la lògica dels filtres i les llistes amb el codi visual dels fragments, el que hem fet és creat la classe `RecetasViewModel`. Aquesta classe guarda les dades i exposa llistes amb `LiveData` per a que les pantalles s'actualitzin soles quan hi ha canvis:

Classe                  |      Què fa 
----------------------------------------------------------------------------------------------------------------------------
RecetasViewModel        |      el que fa es guardar tota la llista de les receptes i la llista de favorits. Després poser les llistes recetas i favorits com a LiveData. A part aquesta classe conté les funcions per filtrar "cumpleFiltro" i afegir/treure favorits "toggleFavorit".

firstFragment           |      És la part que observa el viewModel de les receptes i favorits amb la comanda "observe(viewLifecycleOwner)". Després envia les dades actualitzades a l'adapter evitant d'emmagatzemar cap llista pròpia.

MyRecipeFragment        |      En aquí es comparteix el mateix viewModel mitjançant "by activityViewModels()" i observa el viewModel de la llista dels favorits per mostrar en temps real les receptes marcades com a favorit.

Com fem servir "by activityViewModels()" els dos fragments comparteixen la mateixa instància de ViewModel, gràcies a això quan marquem un favorit o apliquem un filtre en la pantalla la finestra de favorits s'actualitza automàticament.

## 2. Programació de filtres multicriteri

El que vam fer és combinar un cercador de text amb un panell desplegable de filtres per poder cercar receptes permetent que complesin diferents criteris a la vegada:

  a. SearchView (Cercador de temps real)

Vam connectar "setOnQueryTextListener" al SearchView dins del firstFragment, així cada vegada que l'usuari escriu o esborra una lletra el "onQueryTextChange", crida a setInput() del viewModel i la llista es filtra a l'instant.

  b. ChipGroups (Panell de filtres desplegable)

Vam fer que en clicar en l'icona del filtre, es mostri o s'amaga el panell "filterPanel". Dins tenim 3 categories de xips differents:
- **País (`chipGrupoPais`):** Permet triar algún pais concret d'un plat de la recepta.
- **Tipus (`chipGroupTipus`):** Filtra si la recepta és vegetal o no.
- **Gluten (`chipGroupGluten`):** Filtra si el plat porta gluten o no.

En totes les opcions es pot escollir tant com una concreta com totes les opcions.

Quan premem **Aplicar**, s'envien els tres valors al "viewModel" i la funció "cumpleFiltro()" comprova que cada recepta compleixi tots els filtres actius simultàniament. També hem afegit un botó **Limpiar** per reiniciar tots els filtres i mostrar de nou totes les receptes.

## 3. Gestió d'esdeveniments: Favorits i Eliminar amb PopupMenu

Per gestionar les accions sobre cada targeta sense acoblar el codi dins del ViewHolder, el que hem fet és passar les funcions lambda d'onItemFavClick i onDeleteClick des del fragment per l'Adapter:

- **Marcar favorits:** 

Per això està dins de ViewHolder la funció mostrarReceta() quina comprova si la recepta està dins de la llista de favorits per posar la icona del cor plé o cor buit. Al prémer aquest botó es crida el "viewModel.toggleFavorito(receta)".

- **PopupMenu(`Menú contextual per eliminar`):** 

Hem afegit un "setOnLongClickListener" a la targeta de l'itemView dins del ViewHolder, així quan l'usuari manté premuda una recepta, s'obre el menú de "menu_item_receta.xml" i, en prémer el cor una altra vegada, es crida viewModel.eliminar(receta) quin esborra la recepta de la llista de favorits.

## 4. Accessibilitat i usabilitat

Per millorar l'experiència d'usuari i fer l'aplicació més accessible per aquells el que hem fet és aplicar les següents millores:

- Hem afegit descripció a totes les icones i botons interactius sense text.
- També vam afegir una mida tàctil mínima als botons d'acció i icones per facilitar que es pugui clicar i veure còmodament.
- Vam posar tots els textos que n'hi ha els vam afegir als "string.xml".
- Hem fet servir xips de material3, ja que són les versions més recents i també vam fer canvis visuals clars per a que el usuari pugui entendre de manera intuitiva les funcions de la app, com per exemple posar la recepta en favorits.