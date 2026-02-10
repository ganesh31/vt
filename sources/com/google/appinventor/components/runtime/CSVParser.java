package com.google.appinventor.components.runtime;

import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

@DesignerComponent(category = ComponentCategory.EXTRAS, description = "Component for parsing a csv file", iconName = "images/csvparser.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class CSVParser extends AndroidNonvisibleComponent {
    private ComponentContainer a;

    /* renamed from: a, reason: collision with other field name */
    private List<ArrayList<String>> f223a;

    public CSVParser(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f223a = new ArrayList();
        this.a = componentContainer;
    }

    @SimpleFunction(description = "Set the main CSV File With it")
    public void SetCSV(String str) throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        this.f223a.add(new ArrayList<>(Arrays.asList(line.split(","))));
                    } else {
                        bufferedReader.close();
                        return;
                    }
                } finally {
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SimpleFunction(description = "Get Column With Column Number")
    public List GetColumnWithIndex(int i) {
        ArrayList arrayList = new ArrayList();
        Iterator<ArrayList<String>> it = this.f223a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().get(i));
        }
        return arrayList;
    }

    @SimpleFunction(description = "Get Row With Row Number")
    public List GetRowWithIndex(int i) {
        return this.f223a.get(i);
    }

    @SimpleFunction(description = "Get Cell With Column And Row Number")
    public String GetCellWithIndex(int i, int i2) {
        return this.f223a.get(i).get(i2);
    }

    @SimpleFunction(description = "Change the data of a cell with column number and row number")
    public void UpdateCell(String str, int i, int i2) {
        ArrayList<String> arrayList = this.f223a.get(i);
        arrayList.set(i2, str);
        this.f223a.set(i, arrayList);
    }

    @SimpleFunction(description = "Delete Column With Column Number")
    public void DeleteColumnWithIndex(int i) {
        new ArrayList();
        int i2 = 0;
        for (ArrayList<String> arrayList : this.f223a) {
            arrayList.remove(i);
            this.f223a.set(i2, arrayList);
            i2++;
        }
    }

    @SimpleFunction(description = "Deletes a row with certain index")
    public void DeleteRowWithIndex(int i) {
        this.f223a.remove(i);
    }

    @SimpleFunction(description = "Adds column in specific index")
    public void AddColumnWithIndex(YailList yailList, int i) {
        int i2 = 0;
        for (ArrayList<String> arrayList : this.f223a) {
            int i3 = i2 + 1;
            arrayList.add(i, yailList.get(i3).toString());
            this.f223a.set(i2, arrayList);
            i2 = i3;
        }
    }

    @SimpleFunction(description = "Adds row in certain index")
    public void AddRowWithIndex(YailList yailList, int i) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = yailList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        this.f223a.add(i, arrayList);
    }

    @SimpleFunction(description = "Updates column with given index")
    public void UpdateColumnWithIndex(YailList yailList, int i) {
        int i2 = 0;
        for (ArrayList<String> arrayList : this.f223a) {
            int i3 = i2 + 1;
            arrayList.set(i, yailList.get(i3).toString());
            this.f223a.set(i2, arrayList);
            i2 = i3;
        }
    }

    @SimpleFunction(description = "Updates the row with given index")
    public void UpdateRowWithIndex(YailList yailList, int i) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = yailList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        this.f223a.set(i, arrayList);
    }

    @SimpleFunction(description = "Returns the row length")
    public int GetRowsLength() {
        return this.f223a.size();
    }

    @SimpleFunction(description = "Returns the column length")
    public int GetColumnsLength() {
        return this.f223a.get(0).size();
    }

    @SimpleFunction(description = "Returns the CSV String")
    public String GetCSV() {
        String str = "";
        for (ArrayList<String> arrayList : this.f223a) {
            int size = arrayList.size() - 1;
            int i = 0;
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = str + it.next();
                str = i != size ? str2 + "," : str2 + " \n";
                i++;
            }
        }
        return str;
    }
}
