package com.google.appinventor.components.runtime.util;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.text.Html;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.SynchronousQueue;

/* loaded from: classes.dex */
public class AccountChooser {
    private static final String a = "";
    private static final String b = "AccountChooser";
    private static final String c = "account";
    private static final String d = "com.google";

    /* renamed from: a, reason: collision with other field name */
    private AccountManager f1819a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f1820a;
    private String e;
    private String f;
    private String g;

    public AccountChooser(Activity activity, String str, String str2, String str3) {
        this.f1820a = activity;
        this.e = str;
        this.g = str2;
        this.f = str3;
        this.f1819a = AccountManager.get(activity);
    }

    public Account findAccount() {
        Account accountA;
        Account[] accountsByType = this.f1819a.getAccountsByType("com.google");
        if (accountsByType.length == 1) {
            a(accountsByType[0].name);
            return accountsByType[0];
        }
        if (accountsByType.length == 0) {
            String strM242a = m242a();
            if (strM242a != null) {
                a(strM242a);
                return this.f1819a.getAccountsByType("com.google")[0];
            }
            Log.i(b, "User failed to create a valid account");
            return null;
        }
        String strB = b();
        if (strB != null && (accountA = a(strB, accountsByType)) != null) {
            return accountA;
        }
        String strA = a(accountsByType);
        if (strA != null) {
            a(strA);
            return a(strA, accountsByType);
        }
        Log.i(b, "User failed to choose an account");
        return null;
    }

    private Account a(String str, Account[] accountArr) {
        for (Account account : accountArr) {
            if (account.name.equals(str)) {
                Log.i(b, "chose account: " + str);
                return account;
            }
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    private String m242a() {
        Log.i(b, "Adding auth token account ...");
        try {
            String string = this.f1819a.addAccount("com.google", this.e, null, null, this.f1820a, null, null).getResult().getString("authAccount");
            Log.i(b, "created: " + string);
            return string;
        } catch (AuthenticatorException e) {
            e.printStackTrace();
            return null;
        } catch (OperationCanceledException e2) {
            e2.printStackTrace();
            return null;
        } catch (IOException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    private String a(Account[] accountArr) {
        String str;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        new a(accountArr, synchronousQueue).start();
        Log.i(b, "Select: waiting for user...");
        try {
            str = (String) synchronousQueue.take();
        } catch (InterruptedException e) {
            e.printStackTrace();
            str = null;
        }
        Log.i(b, "Selected: " + str);
        if ("".equals(str)) {
            return null;
        }
        return str;
    }

    private SharedPreferences a() {
        return this.f1820a.getSharedPreferences(this.f, 0);
    }

    private String b() {
        return a().getString(c, null);
    }

    private void a(String str) {
        Log.i(b, "persisting account: " + str);
        a().edit().putString(c, str).commit();
    }

    public void forgetAccountName() {
        a().edit().remove(c).commit();
    }

    class a extends Thread implements DialogInterface.OnCancelListener, DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with other field name */
        private SynchronousQueue<String> f1821a;

        /* renamed from: a, reason: collision with other field name */
        private String[] f1822a;

        a(Account[] accountArr, SynchronousQueue<String> synchronousQueue) {
            this.f1821a = synchronousQueue;
            this.f1822a = new String[accountArr.length];
            for (int i = 0; i < accountArr.length; i++) {
                this.f1822a[i] = accountArr[i].name;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AccountChooser.this.f1820a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.util.AccountChooser.a.1
                @Override // java.lang.Runnable
                public void run() {
                    new AlertDialog.Builder(AccountChooser.this.f1820a).setTitle(Html.fromHtml(AccountChooser.this.g)).setOnCancelListener(a.this).setSingleChoiceItems(a.this.f1822a, -1, a.this).show();
                    Log.i(AccountChooser.b, "Dialog showing!");
                }
            });
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) throws InterruptedException {
            try {
                if (i >= 0) {
                    String str = this.f1822a[i];
                    Log.i(AccountChooser.b, "Chose: " + str);
                    this.f1821a.put(str);
                } else {
                    this.f1821a.put("");
                }
            } catch (InterruptedException unused) {
            }
            dialogInterface.dismiss();
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) throws InterruptedException {
            Log.i(AccountChooser.b, "Chose: canceled");
            onClick(dialogInterface, -1);
        }
    }
}
