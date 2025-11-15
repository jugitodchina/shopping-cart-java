import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {
                shoppingcart shoppingcart = new shoppingcart();



// creating the arrayList
                ArrayList<String> shoppingList = new ArrayList<String>();
// defining the list
                shoppingList.add("apples");
                shoppingList.add("orange juice");
                shoppingList.add("apple juice");
                shoppingList.add("celery");
                shoppingList.add("cereal ");
                shoppingList.add("oatmeal");


                // this section of the for loop I forgot to add these <5 comparison operators so the code didn't run


    for( String shoppingCart : shoppingList)
                    System.out.println(shoppingList);

            }




        }

