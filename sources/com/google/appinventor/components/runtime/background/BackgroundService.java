package com.google.appinventor.components.runtime.background;

import android.content.Context;
import android.util.Log;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.appinventor.components.runtime.BackgroundFunctions;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.appinventor.components.runtime.errors.IllegalArgumentError;
import com.google.appinventor.components.runtime.util.YailList;
import gnu.lists.LList;
import gnu.mapping.ProcedureN;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import java.util.Iterator;
import kawa.standard.Scheme;

/* loaded from: classes.dex */
public class BackgroundService extends Worker {
    private final Form a;

    /* renamed from: a, reason: collision with other field name */
    private final String f1788a;

    public BackgroundService(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f1788a = getInputData().getString("PROCEDURE_NAME");
        this.a = BackgroundFunctions.form;
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        try {
            Log.i("Niotron", "Procedure Called: " + this.f1788a);
            a("Call", this.f1788a, null);
            return ListenableWorker.Result.success();
        } catch (Exception e) {
            e.printStackTrace();
            return ListenableWorker.Result.failure();
        }
    }

    private Object a(String str, String str2, YailList yailList) {
        if (str2 == "") {
            return null;
        }
        ProcedureN procedureNC = c(str2);
        if (procedureNC == null) {
            throw new IllegalArgumentError("Unable to locate procedure " + str2 + " in form");
        }
        if (yailList != null) {
            try {
                if (procedureNC.numArgs() != 0) {
                    Object[] objArr = new Object[yailList.size()];
                    int i = 0;
                    Iterator it = yailList.iterator();
                    it.next();
                    while (it.hasNext()) {
                        objArr[i] = it.next();
                        i++;
                    }
                    return procedureNC.applyN(objArr);
                }
            } catch (Throwable th) {
                this.a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.background.BackgroundService.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.e("BackgroundFunctions", "Error: " + th.getMessage());
                    }
                });
                th.printStackTrace();
                return "";
            }
        }
        return procedureNC.apply0();
    }

    private ProcedureN a(String str) {
        try {
            Object objEval = Scheme.getInstance().eval("(begin (require <com.google.youngandroid.runtime>)(get-var p$" + str + "))");
            if (objEval instanceof ProcedureN) {
                return (ProcedureN) objEval;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Wanted a procedure, but got a ");
            sb.append(objEval == null ? "null" : objEval.getClass().toString());
            Log.e("BackgroundFunctions", sb.toString());
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private ProcedureN b(String str) {
        Object obj;
        try {
            LList lList = (LList) this.a.getClass().getField("global$Mnvars$Mnto$Mncreate").get(this.a);
            SimpleSymbol simpleSymbol = new SimpleSymbol("p$" + str);
            Iterator it = lList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                if (!LList.Empty.equals(next)) {
                    LList lList2 = (LList) next;
                    if (((Symbol) lList2.get(0)).getName().equals(simpleSymbol.getName())) {
                        obj = lList2.get(1);
                        break;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (obj instanceof ProcedureN) {
            return (ProcedureN) ((ProcedureN) obj).apply0();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Wanted a procedure, but got a ");
        sb.append(obj == null ? "null" : obj.getClass().toString());
        Log.e("BackgroundFunctions", sb.toString());
        return null;
    }

    private ProcedureN c(String str) {
        if (this.a instanceof ReplForm) {
            return a(str);
        }
        return b(str);
    }
}
