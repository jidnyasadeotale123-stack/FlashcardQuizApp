package com.codealpha.flashcards;
import android.app.*; import android.os.Bundle; import android.widget.*;
import org.json.*; import java.util.*;
public class MainActivity extends Activity {
 TextView question,answer,counter; ArrayList<String> qs=new ArrayList<>(),as=new ArrayList<>();
 int index=0; boolean showing=false;
 public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_main);
 question=findViewById(R.id.question);answer=findViewById(R.id.answer);counter=findViewById(R.id.counter);load();
 if(qs.isEmpty()){qs.add("What is Java?");as.add("Java is an object-oriented programming language.");qs.add("What is Android?");as.add("Android is a mobile operating system.");qs.add("What is an Activity?");as.add("An Activity represents an app screen.");save();}
 findViewById(R.id.showAnswer).setOnClickListener(v->{showing=!showing;show();});
 findViewById(R.id.next).setOnClickListener(v->{if(!qs.isEmpty()){index=(index+1)%qs.size();showing=false;show();}});
 findViewById(R.id.previous).setOnClickListener(v->{if(!qs.isEmpty()){index=(index-1+qs.size())%qs.size();showing=false;show();}});
 findViewById(R.id.add).setOnClickListener(v->dialog(false));findViewById(R.id.edit).setOnClickListener(v->{if(!qs.isEmpty())dialog(true);});
 findViewById(R.id.delete).setOnClickListener(v->remove());show();}
 void show(){boolean empty=qs.isEmpty();question.setText(empty?"No flashcards yet":qs.get(index));answer.setText(!empty&&showing?as.get(index):"");
 counter.setText(empty?"0 cards":"Card "+(index+1)+" of "+qs.size());((Button)findViewById(R.id.showAnswer)).setText(showing?"Hide Answer":"Show Answer");
 findViewById(R.id.showAnswer).setEnabled(!empty);findViewById(R.id.edit).setEnabled(!empty);findViewById(R.id.delete).setEnabled(!empty);}
 void dialog(boolean edit){LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(25,5,25,0);EditText q=new EditText(this),a=new EditText(this);q.setHint("Question");a.setHint("Answer");
 if(edit){q.setText(qs.get(index));a.setText(as.get(index));}box.addView(q);box.addView(a);
 new AlertDialog.Builder(this).setTitle(edit?"Edit flashcard":"Add flashcard").setView(box).setNegativeButton("Cancel",null).setPositiveButton("Save",(d,w)->{
 String x=q.getText().toString().trim(),y=a.getText().toString().trim();if(x.isEmpty()||y.isEmpty()){toast("Enter question and answer");return;}
 if(edit){qs.set(index,x);as.set(index,y);}else{qs.add(x);as.add(y);index=qs.size()-1;}showing=false;save();show();}).show();}
 void remove(){if(qs.isEmpty())return;new AlertDialog.Builder(this).setMessage("Delete this card?").setNegativeButton("Cancel",null).setPositiveButton("Delete",(d,w)->{
 qs.remove(index);as.remove(index);index=Math.max(0,Math.min(index,qs.size()-1));showing=false;save();show();}).show();}
 void save(){JSONArray a=new JSONArray();try{for(int i=0;i<qs.size();i++){JSONObject o=new JSONObject();o.put("q",qs.get(i));o.put("a",as.get(i));a.put(o);}getPreferences(0).edit().putString("cards",a.toString()).apply();}catch(Exception e){toast("Save failed");}}
 void load(){try{JSONArray a=new JSONArray(getPreferences(0).getString("cards","[]"));for(int i=0;i<a.length();i++){JSONObject o=a.getJSONObject(i);qs.add(o.getString("q"));as.add(o.getString("a"));}}catch(Exception e){qs.clear();as.clear();}}
 void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
}
