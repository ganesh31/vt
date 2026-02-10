package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: assets/audience_network.dex */
public final class H5 {
    public static byte[] A08;
    public static String[] A09 = {"tUmPyJA995IehdlgYh1M2HtFJdqk2qFq", "MsgCzq1VVfM7rzT56hJDHksvV5yXe4gF", "4HQ7m4N6DkH9M0uOuKNVPqKigOQvjf6k", "N6cNHUUPL7Fh24xE6qmpU0ogNc5efwpW", "s0cCARPqV4C670oPtvU1gEMcVzhG", "NrezJK25om3nHdODHZffKD7POu79MIOp", "J5KrgCJUtsnBlTAtkJ9UTDt78OFQHXma", "N8WE0W2EMF4cGNiI42Wit4NkXIy23rap"};
    public C0499Hj A00;
    public boolean A01;
    public final SparseArray<String> A02;
    public final HF A03;
    public final HashMap<String, H4> A04;
    public final Cipher A05;
    public final SecretKeySpec A06;
    public final boolean A07;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A08 = new byte[]{Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_READY, -72, Ev3Constants.Opcode.MAILBOX_READY, -32, -18, Ev3Constants.Opcode.READ32, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, Ev3Constants.Opcode.READ32, -21, -26, -34, -18, Ev3Constants.Opcode.COM_READY, -21, Ev3Constants.Opcode.MAILBOX_READY, -33, -33, -28, -23, -30, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -66, -67, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -67, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -72, -67, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -57, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -57, -72};
    }

    static {
        A05();
    }

    public H5(File file, @Nullable byte[] bArr, boolean z) {
        this.A07 = z;
        if (bArr != null) {
            HD.A03(bArr.length == 16);
            try {
                this.A05 = A03();
                this.A06 = new SecretKeySpec(bArr, A02(0, 3, 51));
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            HD.A04(!z);
            this.A05 = null;
            this.A06 = null;
        }
        this.A04 = new HashMap<>();
        this.A02 = new SparseArray<>();
        this.A03 = new HF(new File(file, A02(25, 24, 29)));
    }

    public static int A00(SparseArray<String> idToKey) {
        int id;
        int size = idToKey.size();
        if (size == 0) {
            id = 0;
        } else {
            int size2 = size - 1;
            id = idToKey.keyAt(size2) + 1;
        }
        if (id < 0) {
            id = 0;
            while (id < size) {
                int size3 = idToKey.keyAt(id);
                if (id != size3) {
                    break;
                }
                id++;
            }
        }
        return id;
    }

    private H4 A01(String str) {
        int id = A00(this.A02);
        H4 cachedContent = new H4(id, str);
        A06(cachedContent);
        this.A01 = true;
        return cachedContent;
    }

    public static Cipher A03() throws NoSuchPaddingException, NoSuchAlgorithmException {
        int i = C0508Hs.A02;
        String strA02 = A02(3, 20, 105);
        if (i == 18) {
            try {
                return Cipher.getInstance(strA02, A02(23, 2, 95));
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance(strA02);
    }

    private void A04() throws IOException {
        try {
            try {
                OutputStream outputStream = this.A03.A04();
                if (this.A00 == null) {
                    this.A00 = new C0499Hj(outputStream);
                } else {
                    this.A00.A00(outputStream);
                }
                DataOutputStream output = new DataOutputStream(this.A00);
                DataOutputStream dataOutputStream = output;
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(this.A07 ? 1 : 0);
                if (this.A07) {
                    byte[] bArr = new byte[16];
                    new Random().nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        this.A05.init(1, this.A06, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        DataOutputStream output2 = new DataOutputStream(new CipherOutputStream(this.A00, this.A05));
                        dataOutputStream = output2;
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(this.A04.size());
                int iA03 = 0;
                for (H4 h4 : this.A04.values()) {
                    h4.A0A(dataOutputStream);
                    iA03 += h4.A03(2);
                }
                dataOutputStream.writeInt(iA03);
                this.A03.A06(dataOutputStream);
                C0508Hs.A0X(null);
            } catch (IOException e2) {
                throw new C0485Gv(e2);
            }
        } catch (Throwable th) {
            C0508Hs.A0X(null);
            throw th;
        }
    }

    private void A06(H4 h4) {
        this.A04.put(h4.A03, h4);
        this.A02.put(h4.A02, h4.A03);
    }

    private boolean A07() throws IOException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.A03.A03());
            DataInputStream input = new DataInputStream(bufferedInputStream);
            DataInputStream dataInputStream = input;
            int hashCode = dataInputStream.readInt();
            if (hashCode >= 0) {
                if (A09[5].charAt(29) == 'y') {
                    throw new RuntimeException();
                }
                A09[2] = "8D0UmEy2ZnW8UG7osX1W3JX0L9oaaEfw";
                if (hashCode <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.A05 == null) {
                            C0508Hs.A0X(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.A05.init(2, this.A06, new IvParameterSpec(bArr));
                            DataInputStream input2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.A05));
                            dataInputStream = input2;
                        } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                            throw new IllegalStateException(e);
                        }
                    } else if (this.A07) {
                        this.A01 = true;
                    }
                    int i = dataInputStream.readInt();
                    int version = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        H4 h4A00 = H4.A00(hashCode, dataInputStream);
                        A06(h4A00);
                        version += h4A00.A03(hashCode);
                    }
                    int i3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (i3 != version || !z) {
                        C0508Hs.A0X(dataInputStream);
                        return false;
                    }
                    C0508Hs.A0X(dataInputStream);
                    return true;
                }
            }
            C0508Hs.A0X(dataInputStream);
            return false;
        } catch (IOException unused) {
            if (0 != 0) {
                C0508Hs.A0X(null);
            }
            return false;
        } catch (Throwable th) {
            if (0 != 0) {
                C0508Hs.A0X(null);
            }
            throw th;
        }
    }

    public final int A08(String str) {
        return A0A(str).A02;
    }

    public final H4 A09(String str) {
        return this.A04.get(str);
    }

    public final H4 A0A(String str) {
        H4 cachedContent = this.A04.get(str);
        return cachedContent == null ? A01(str) : cachedContent;
    }

    public final H7 A0B(String str) {
        H4 cachedContent = A09(str);
        return cachedContent != null ? cachedContent.A05() : UR.A04;
    }

    public final String A0C(int i) {
        return this.A02.get(i);
    }

    public final Collection<H4> A0D() {
        return this.A04.values();
    }

    public final void A0E() {
        HD.A04(!this.A01);
        if (!A07()) {
            this.A03.A05();
            this.A04.clear();
            this.A02.clear();
        }
    }

    public final void A0F() {
        String[] strArr = new String[this.A04.size()];
        this.A04.keySet().toArray(strArr);
        for (String str : strArr) {
            A0H(str);
        }
    }

    public final void A0G() throws IOException {
        if (!this.A01) {
            return;
        }
        A04();
        this.A01 = false;
    }

    public final void A0H(String str) {
        H4 h4 = this.A04.get(str);
        if (h4 != null && h4.A0C() && !h4.A0D()) {
            this.A04.remove(str);
            this.A02.remove(h4.A02);
            if (A09[7].charAt(6) != '2') {
                throw new RuntimeException();
            }
            A09[7] = "jdWRL72EOrbCMRK3hJiACfcup0he26HP";
            this.A01 = true;
        }
    }

    public final void A0I(String str, H9 h9) {
        H4 cachedContent = A0A(str);
        if (cachedContent.A0F(h9)) {
            this.A01 = true;
        }
    }
}
