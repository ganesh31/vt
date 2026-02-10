package com.onesignal;

import android.content.Context;
import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.PurchasingService;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.ProductDataResponse;
import com.amazon.device.iap.model.PurchaseResponse;
import com.amazon.device.iap.model.PurchaseUpdatesResponse;
import com.amazon.device.iap.model.RequestId;
import com.amazon.device.iap.model.UserDataResponse;
import com.onesignal.OneSignal;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
class TrackAmazonPurchase {
    private boolean canTrack;
    private Context context;
    private Field listenerHandlerField;
    private Object listenerHandlerObject;
    private OSPurchasingListener osPurchasingListener;
    private boolean registerListenerOnMainThread;

    TrackAmazonPurchase(Context context) throws NoSuchFieldException, ClassNotFoundException {
        this.canTrack = false;
        this.registerListenerOnMainThread = false;
        this.context = context;
        try {
            Class<?> cls = Class.forName("com.amazon.device.iap.internal.d");
            try {
                this.listenerHandlerObject = cls.getMethod("d", new Class[0]).invoke(null, new Object[0]);
            } catch (NullPointerException unused) {
                this.listenerHandlerObject = cls.getMethod("e", new Class[0]).invoke(null, new Object[0]);
                this.registerListenerOnMainThread = true;
            }
            Field declaredField = cls.getDeclaredField("f");
            this.listenerHandlerField = declaredField;
            declaredField.setAccessible(true);
            OSPurchasingListener oSPurchasingListener = new OSPurchasingListener();
            this.osPurchasingListener = oSPurchasingListener;
            oSPurchasingListener.orgPurchasingListener = (PurchasingListener) this.listenerHandlerField.get(this.listenerHandlerObject);
            this.canTrack = true;
            setListener();
        } catch (ClassCastException e) {
            logAmazonIAPListenerError(e);
        } catch (ClassNotFoundException e2) {
            logAmazonIAPListenerError(e2);
        } catch (IllegalAccessException e3) {
            logAmazonIAPListenerError(e3);
        } catch (NoSuchFieldException e4) {
            logAmazonIAPListenerError(e4);
        } catch (NoSuchMethodException e5) {
            logAmazonIAPListenerError(e5);
        } catch (InvocationTargetException e6) {
            logAmazonIAPListenerError(e6);
        }
    }

    private static void logAmazonIAPListenerError(Exception exc) {
        OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Error adding Amazon IAP listener.", exc);
        exc.printStackTrace();
    }

    private void setListener() {
        if (this.registerListenerOnMainThread) {
            OSUtils.runOnMainUIThread(new Runnable() { // from class: com.onesignal.TrackAmazonPurchase.1
                @Override // java.lang.Runnable
                public void run() {
                    PurchasingService.registerListener(TrackAmazonPurchase.this.context, TrackAmazonPurchase.this.osPurchasingListener);
                }
            });
        } else {
            PurchasingService.registerListener(this.context, this.osPurchasingListener);
        }
    }

    void checkListener() {
        if (this.canTrack) {
            try {
                PurchasingListener purchasingListener = (PurchasingListener) this.listenerHandlerField.get(this.listenerHandlerObject);
                if (purchasingListener != this.osPurchasingListener) {
                    this.osPurchasingListener.orgPurchasingListener = purchasingListener;
                    setListener();
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    private class OSPurchasingListener implements PurchasingListener {
        private String currentMarket;
        private RequestId lastRequestId;
        PurchasingListener orgPurchasingListener;

        private OSPurchasingListener() {
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.lang.String marketToCurrencyCode(java.lang.String r3) {
            /*
                r2 = this;
                int r0 = r3.hashCode()
                r1 = 2100(0x834, float:2.943E-42)
                if (r0 == r1) goto L89
                r1 = 2128(0x850, float:2.982E-42)
                if (r0 == r1) goto L7e
                r1 = 2142(0x85e, float:3.002E-42)
                if (r0 == r1) goto L74
                r1 = 2177(0x881, float:3.05E-42)
                if (r0 == r1) goto L6a
                r1 = 2222(0x8ae, float:3.114E-42)
                if (r0 == r1) goto L60
                r1 = 2252(0x8cc, float:3.156E-42)
                if (r0 == r1) goto L56
                r1 = 2267(0x8db, float:3.177E-42)
                if (r0 == r1) goto L4c
                r1 = 2347(0x92b, float:3.289E-42)
                if (r0 == r1) goto L42
                r1 = 2374(0x946, float:3.327E-42)
                if (r0 == r1) goto L38
                r1 = 2718(0xa9e, float:3.809E-42)
                if (r0 == r1) goto L2e
                goto L94
            L2e:
                java.lang.String r0 = "US"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 0
                goto L95
            L38:
                java.lang.String r0 = "JP"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 6
                goto L95
            L42:
                java.lang.String r0 = "IT"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 5
                goto L95
            L4c:
                java.lang.String r0 = "GB"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 1
                goto L95
            L56:
                java.lang.String r0 = "FR"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 3
                goto L95
            L60:
                java.lang.String r0 = "ES"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 4
                goto L95
            L6a:
                java.lang.String r0 = "DE"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 2
                goto L95
            L74:
                java.lang.String r0 = "CA"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 7
                goto L95
            L7e:
                java.lang.String r0 = "BR"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 8
                goto L95
            L89:
                java.lang.String r0 = "AU"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L94
                r3 = 9
                goto L95
            L94:
                r3 = -1
            L95:
                switch(r3) {
                    case 0: goto Lad;
                    case 1: goto Laa;
                    case 2: goto La7;
                    case 3: goto La7;
                    case 4: goto La7;
                    case 5: goto La7;
                    case 6: goto La4;
                    case 7: goto La1;
                    case 8: goto L9e;
                    case 9: goto L9b;
                    default: goto L98;
                }
            L98:
                java.lang.String r3 = ""
                return r3
            L9b:
                java.lang.String r3 = "AUD"
                return r3
            L9e:
                java.lang.String r3 = "BRL"
                return r3
            La1:
                java.lang.String r3 = "CDN"
                return r3
            La4:
                java.lang.String r3 = "JPY"
                return r3
            La7:
                java.lang.String r3 = "EUR"
                return r3
            Laa:
                java.lang.String r3 = "GBP"
                return r3
            Lad:
                java.lang.String r3 = "USD"
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.TrackAmazonPurchase.OSPurchasingListener.marketToCurrencyCode(java.lang.String):java.lang.String");
        }

        public void onProductDataResponse(ProductDataResponse productDataResponse) throws JSONException {
            RequestId requestId = this.lastRequestId;
            if (requestId != null && requestId.toString().equals(productDataResponse.getRequestId().toString())) {
                try {
                    if (AnonymousClass2.$SwitchMap$com$amazon$device$iap$model$ProductDataResponse$RequestStatus[productDataResponse.getRequestStatus().ordinal()] != 1) {
                        return;
                    }
                    JSONArray jSONArray = new JSONArray();
                    Map productData = productDataResponse.getProductData();
                    Iterator it = productData.keySet().iterator();
                    while (it.hasNext()) {
                        Product product = (Product) productData.get((String) it.next());
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("sku", product.getSku());
                        jSONObject.put("iso", marketToCurrencyCode(this.currentMarket));
                        String price = product.getPrice();
                        if (!price.matches("^[0-9]")) {
                            price = price.substring(1);
                        }
                        jSONObject.put("amount", price);
                        jSONArray.put(jSONObject);
                    }
                    OneSignal.sendPurchases(jSONArray, false, null);
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
            PurchasingListener purchasingListener = this.orgPurchasingListener;
            if (purchasingListener != null) {
                purchasingListener.onProductDataResponse(productDataResponse);
            }
        }

        public void onPurchaseResponse(PurchaseResponse purchaseResponse) {
            if (purchaseResponse.getRequestStatus() == PurchaseResponse.RequestStatus.SUCCESSFUL) {
                this.currentMarket = purchaseResponse.getUserData().getMarketplace();
                HashSet hashSet = new HashSet();
                hashSet.add(purchaseResponse.getReceipt().getSku());
                this.lastRequestId = PurchasingService.getProductData(hashSet);
            }
            PurchasingListener purchasingListener = this.orgPurchasingListener;
            if (purchasingListener != null) {
                purchasingListener.onPurchaseResponse(purchaseResponse);
            }
        }

        public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse purchaseUpdatesResponse) {
            PurchasingListener purchasingListener = this.orgPurchasingListener;
            if (purchasingListener != null) {
                purchasingListener.onPurchaseUpdatesResponse(purchaseUpdatesResponse);
            }
        }

        public void onUserDataResponse(UserDataResponse userDataResponse) {
            PurchasingListener purchasingListener = this.orgPurchasingListener;
            if (purchasingListener != null) {
                purchasingListener.onUserDataResponse(userDataResponse);
            }
        }
    }

    /* renamed from: com.onesignal.TrackAmazonPurchase$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$device$iap$model$ProductDataResponse$RequestStatus;

        static {
            int[] iArr = new int[ProductDataResponse.RequestStatus.values().length];
            $SwitchMap$com$amazon$device$iap$model$ProductDataResponse$RequestStatus = iArr;
            try {
                iArr[ProductDataResponse.RequestStatus.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}
