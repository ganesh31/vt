package com.google.appinventor.components.runtime;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesActivities;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.annotations.androidmanifest.ActionElement;
import com.google.appinventor.components.annotations.androidmanifest.ActivityElement;
import com.google.appinventor.components.annotations.androidmanifest.IntentFilterElement;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import twitter4j.DirectMessage;
import twitter4j.Query;
import twitter4j.Status;
import twitter4j.StatusUpdate;
import twitter4j.TwitterException;
import twitter4j.TwitterFactory;
import twitter4j.User;
import twitter4j.auth.AccessToken;
import twitter4j.auth.RequestToken;

@SimpleObject
@UsesActivities(activities = {@ActivityElement(configChanges = "orientation|keyboardHidden", intentFilters = {@IntentFilterElement(actionElements = {@ActionElement(name = "android.intent.action.MAIN")})}, name = "com.google.appinventor.components.runtime.WebViewActivity", screenOrientation = "behind")})
@UsesPermissions(permissionNames = "android.permission.INTERNET")
@DesignerComponent(category = ComponentCategory.SOCIAL, description = "A non-visible component that enables communication with <a href=\"http://www.twitter.com\" target=\"_blank\">Twitter</a>. Once a user has logged into their Twitter account (and the authorization has been confirmed successful by the <code>IsAuthorized</code> event), many more operations are available:<ul><li> Searching Twitter for tweets or labels (<code>SearchTwitter</code>)</li>\n<li> Sending a Tweet (<code>Tweet</code>)     </li>\n<li> Sending a Tweet with an Image (<code>TweetWithImage</code>)     </li>\n<li> Directing a message to a specific user      (<code>DirectMessage</code>)</li>\n <li> Receiving the most recent messages directed to the logged-in user      (<code>RequestDirectMessages</code>)</li>\n <li> Following a specific user (<code>Follow</code>)</li>\n<li> Ceasing to follow a specific user (<code>StopFollowing</code>)</li>\n<li> Getting a list of users following the logged-in user      (<code>RequestFollowers</code>)</li>\n <li> Getting the most recent messages of users followed by the      logged-in user (<code>RequestFriendTimeline</code>)</li>\n <li> Getting the most recent mentions of the logged-in user      (<code>RequestMentions</code>)</li></ul></p>\n <p>You must obtain a Consumer Key and Consumer Secret for Twitter authorization  specific to your app from http://twitter.com/oauth_clients/new", iconName = "images/twitter.png", nonVisible = true, version = 4)
@UsesLibraries(libraries = "twitter4j.jar,twitter4jmedia.jar")
/* loaded from: classes.dex */
public final class Twitter extends AndroidNonvisibleComponent implements ActivityResultListener, Component {
    private static final String a = "TwitterOauthAccessToken";
    private static final String b = "TwitterOauthAccessSecret";
    private static final String c = "160";
    private static final String d = "twitter";
    private static final String e = "niotron://twitter";
    private static final String f = WebViewActivity.class.getName();
    private static final String k = "20";

    /* renamed from: a, reason: collision with other field name */
    private final int f1684a;

    /* renamed from: a, reason: collision with other field name */
    private final SharedPreferences f1685a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f1686a;

    /* renamed from: a, reason: collision with other field name */
    private final ComponentContainer f1687a;

    /* renamed from: a, reason: collision with other field name */
    private final List<String> f1688a;

    /* renamed from: a, reason: collision with other field name */
    private twitter4j.Twitter f1689a;

    /* renamed from: a, reason: collision with other field name */
    private AccessToken f1690a;

    /* renamed from: a, reason: collision with other field name */
    private RequestToken f1691a;

    /* renamed from: b, reason: collision with other field name */
    private final List<String> f1692b;

    /* renamed from: c, reason: collision with other field name */
    private final List<List<String>> f1693c;

    /* renamed from: d, reason: collision with other field name */
    private final List<String> f1694d;

    /* renamed from: e, reason: collision with other field name */
    private final List<String> f1695e;
    private String g;
    private String h;
    private String i;
    private String j;

    public Twitter(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.f1687a = componentContainer;
        this.f1686a = new Handler();
        this.f1688a = new ArrayList();
        this.f1692b = new ArrayList();
        this.f1693c = new ArrayList();
        this.f1694d = new ArrayList();
        this.f1695e = new ArrayList();
        this.f1685a = componentContainer.$context().getSharedPreferences("Twitter", 0);
        this.f1690a = m218a();
        this.f1684a = this.form.registerForActivityResult(this);
    }

    @SimpleFunction(description = "Twitter's API no longer supports login via username and password. Use the Authorize call instead.", userVisible = false)
    public void Login(String str, String str2) {
        this.form.dispatchErrorOccurredEvent(this, "Login", 301, new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The user name of the authorized user. Empty if there is no authorized user.")
    public String Username() {
        return this.j;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String ConsumerKey() {
        return this.g;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The the consumer key to be used when authorizing with Twitter via OAuth.")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void ConsumerKey(String str) {
        this.g = str;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String ConsumerSecret() {
        return this.h;
    }

    @SimpleProperty(description = "The consumer secret to be used when authorizing with Twitter via OAuth")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void ConsumerSecret(String str) {
        this.h = str;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    @Deprecated
    public String TwitPic_API_Key() {
        return this.i;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The API Key for image uploading, provided by TwitPic.")
    @Deprecated
    public void TwitPic_API_Key(String str) {
        this.i = str;
    }

    @SimpleEvent(description = "This event is raised after the program calls <code>Authorize</code> if the authorization was successful.  It is also called after a call to <code>CheckAuthorized</code> if we already have a valid access token. After this event has been raised, any other method for this component can be called.")
    public void IsAuthorized() {
        EventDispatcher.dispatchEvent(this, "IsAuthorized", new Object[0]);
    }

    @SimpleFunction(description = "Redirects user to login to Twitter via the Web browser using the OAuth protocol if we don't already have authorization.")
    public void Authorize() {
        if (this.g.length() == 0 || this.h.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "Authorize", 302, new Object[0]);
            return;
        }
        if (this.f1689a == null) {
            this.f1689a = new TwitterFactory().getInstance();
        }
        final String str = this.g;
        final String str2 = this.h;
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.1
            @Override // java.lang.Runnable
            public void run() {
                if (Twitter.this.a(str, str2)) {
                    Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.IsAuthorized();
                        }
                    });
                    return;
                }
                try {
                    Twitter.this.f1689a.setOAuthConsumer(str, str2);
                    RequestToken oAuthRequestToken = Twitter.this.f1689a.getOAuthRequestToken(Twitter.e);
                    String authorizationURL = oAuthRequestToken.getAuthorizationURL();
                    Twitter.this.f1691a = oAuthRequestToken;
                    Intent intent = new Intent("android.intent.action.MAIN", Uri.parse(authorizationURL));
                    intent.setClassName(Twitter.this.f1687a.$context(), Twitter.f);
                    Twitter.this.f1687a.$context().startActivityForResult(intent, Twitter.this.f1684a);
                } catch (IllegalStateException unused) {
                    Log.e("Twitter", "OAuthConsumer was already set: launch IsAuthorized()");
                    Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.IsAuthorized();
                        }
                    });
                } catch (TwitterException e2) {
                    Log.i("Twitter", "Got exception: " + e2.getMessage());
                    e2.printStackTrace();
                    Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "Authorize", 303, e2.getMessage());
                    Twitter.this.DeAuthorize();
                }
            }
        });
    }

    @SimpleFunction(description = "Checks whether we already have access, and if so, causes IsAuthorized event handler to be called.")
    public void CheckAuthorized() {
        final String str = this.g;
        final String str2 = this.h;
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.6
            @Override // java.lang.Runnable
            public void run() {
                if (Twitter.this.a(str, str2)) {
                    Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.IsAuthorized();
                        }
                    });
                }
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        Log.i("Twitter", "Got result " + i2);
        if (intent != null) {
            Uri data = intent.getData();
            if (data != null) {
                Log.i("Twitter", "Intent URI: " + data.toString());
                final String queryParameter = data.getQueryParameter("oauth_verifier");
                if (this.f1689a == null) {
                    Log.e("Twitter", "twitter field is unexpectedly null");
                    this.form.dispatchErrorOccurredEvent(this, "Authorize", 304, "internal error: can't access Twitter library");
                    new RuntimeException().printStackTrace();
                }
                if (this.f1691a != null && queryParameter != null && queryParameter.length() != 0) {
                    AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.7
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                AccessToken oAuthAccessToken = Twitter.this.f1689a.getOAuthAccessToken(Twitter.this.f1691a, queryParameter);
                                Twitter.this.f1690a = oAuthAccessToken;
                                Twitter.this.j = Twitter.this.f1690a.getScreenName();
                                Twitter.this.a(oAuthAccessToken);
                                Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.7.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Twitter.this.IsAuthorized();
                                    }
                                });
                            } catch (TwitterException e2) {
                                Log.e("Twitter", "Got exception: " + e2.getMessage());
                                e2.printStackTrace();
                                Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "Authorize", 304, e2.getMessage());
                                Twitter.this.m221a();
                            }
                        }
                    });
                    return;
                } else {
                    this.form.dispatchErrorOccurredEvent(this, "Authorize", 305, new Object[0]);
                    m221a();
                    return;
                }
            }
            Log.e("Twitter", "uri returned from WebView activity was unexpectedly null");
            m221a();
            return;
        }
        Log.e("Twitter", "intent returned from WebView activity was unexpectedly null");
        m221a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AccessToken accessToken) {
        SharedPreferences.Editor editorEdit = this.f1685a.edit();
        if (accessToken == null) {
            editorEdit.remove(a);
            editorEdit.remove(b);
        } else {
            editorEdit.putString(a, accessToken.getToken());
            editorEdit.putString(b, accessToken.getTokenSecret());
        }
        editorEdit.commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    private AccessToken m218a() {
        String string = this.f1685a.getString(a, "");
        String string2 = this.f1685a.getString(b, "");
        if (string.length() == 0 || string2.length() == 0) {
            return null;
        }
        return new AccessToken(string, string2);
    }

    @SimpleFunction(description = "Removes Twitter authorization from this running app instance")
    public void DeAuthorize() {
        m221a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: collision with other method in class */
    public void m221a() {
        this.f1691a = null;
        this.f1690a = null;
        this.j = "";
        twitter4j.Twitter twitter = this.f1689a;
        this.f1689a = null;
        a((AccessToken) null);
        if (twitter != null) {
            twitter.setOAuthAccessToken((AccessToken) null);
        }
    }

    @SimpleFunction(description = "This sends a tweet as the logged-in user with the specified Text, which will be trimmed if it exceeds 160 characters. <p><u>Requirements</u>: This should only be called after the <code>IsAuthorized</code> event has been raised, indicating that the user has successfully logged in to Twitter.</p>")
    public void Tweet(final String str) {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "Tweet", 306, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Twitter.this.f1689a.updateStatus(str);
                    } catch (TwitterException e2) {
                        Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "Tweet", 306, e2.getMessage());
                    }
                }
            });
        }
    }

    @SimpleFunction(description = "This sends a tweet as the logged-in user with the specified Text and a path to the image to be uploaded, which will be trimmed if it exceeds 160 characters. If an image is not found or invalid, only the text will be tweeted.<p><u>Requirements</u>: This should only be called after the <code>IsAuthorized</code> event has been raised, indicating that the user has successfully logged in to Twitter.</p>")
    public void TweetWithImage(final String str, final String str2) {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "TweetWithImage", 306, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String strReplace = str2;
                        if (strReplace.startsWith("file://")) {
                            strReplace = str2.replace("file://", "");
                        }
                        java.io.File file = new java.io.File(strReplace);
                        if (file.exists()) {
                            StatusUpdate statusUpdate = new StatusUpdate(str);
                            statusUpdate.setMedia(file);
                            Twitter.this.f1689a.updateStatus(statusUpdate);
                            return;
                        }
                        Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "TweetWithImage", 315, new Object[0]);
                    } catch (TwitterException e2) {
                        Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "TweetWithImage", 306, e2.getMessage());
                    }
                }
            });
        }
    }

    @SimpleFunction(description = "Requests the 20 most recent mentions of the logged-in user.  When the mentions have been retrieved, the system will raise the <code>MentionsReceived</code> event and set the <code>Mentions</code> property to the list of mentions.<p><u>Requirements</u>: This should only be called after the <code>IsAuthorized</code> event has been raised, indicating that the user has successfully logged in to Twitter.</p>")
    public void RequestMentions() {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "RequestMentions", 307, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new AnonymousClass10());
        }
    }

    /* renamed from: com.google.appinventor.components.runtime.Twitter$10, reason: invalid class name */
    class AnonymousClass10 implements Runnable {

        /* renamed from: a, reason: collision with other field name */
        List<Status> f1697a = Collections.emptyList();

        AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            Runnable runnable;
            try {
                try {
                    this.f1697a = Twitter.this.f1689a.getMentionsTimeline();
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1688a.clear();
                            for (Status status : AnonymousClass10.this.f1697a) {
                                Twitter.this.f1688a.add(status.getUser().getScreenName() + " " + status.getText());
                            }
                            Twitter.this.MentionsReceived(Twitter.this.f1688a);
                        }
                    };
                } catch (TwitterException e) {
                    Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "RequestMentions", 307, e.getMessage());
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1688a.clear();
                            for (Status status : AnonymousClass10.this.f1697a) {
                                Twitter.this.f1688a.add(status.getUser().getScreenName() + " " + status.getText());
                            }
                            Twitter.this.MentionsReceived(Twitter.this.f1688a);
                        }
                    };
                }
                handler.post(runnable);
            } catch (Throwable th) {
                Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.10.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Twitter.this.f1688a.clear();
                        for (Status status : AnonymousClass10.this.f1697a) {
                            Twitter.this.f1688a.add(status.getUser().getScreenName() + " " + status.getText());
                        }
                        Twitter.this.MentionsReceived(Twitter.this.f1688a);
                    }
                });
                throw th;
            }
        }
    }

    @SimpleEvent(description = "This event is raised when the mentions of the logged-in user requested through <code>RequestMentions</code> have been retrieved.  A list of the mentions can then be found in the <code>mentions</code> parameter or the <code>Mentions</code> property.")
    public void MentionsReceived(List<String> list) {
        EventDispatcher.dispatchEvent(this, "MentionsReceived", list);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "This property contains a list of mentions of the logged-in user.  Initially, the list is empty.  To set it, the program must: <ol> <li> Call the <code>Authorize</code> method.</li> <li> Wait for the <code>IsAuthorized</code> event.</li> <li> Call the <code>RequestMentions</code> method.</li> <li> Wait for the <code>MentionsReceived</code> event.</li></ol>\nThe value of this property will then be set to the list of mentions (and will maintain its value until any subsequent calls to <code>RequestMentions</code>).")
    public List<String> Mentions() {
        return this.f1688a;
    }

    @SimpleFunction
    public void RequestFollowers() {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "RequestFollowers", 308, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new AnonymousClass11());
        }
    }

    /* renamed from: com.google.appinventor.components.runtime.Twitter$11, reason: invalid class name */
    class AnonymousClass11 implements Runnable {

        /* renamed from: a, reason: collision with other field name */
        List<User> f1698a = new ArrayList();

        AnonymousClass11() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            Runnable runnable;
            try {
                try {
                    for (long j : Twitter.this.f1689a.getFollowersIDs(-1L).getIDs()) {
                        this.f1698a.add(Twitter.this.f1689a.showUser(j));
                    }
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1692b.clear();
                            Iterator<User> it = AnonymousClass11.this.f1698a.iterator();
                            while (it.hasNext()) {
                                Twitter.this.f1692b.add(it.next().getName());
                            }
                            Twitter.this.FollowersReceived(Twitter.this.f1692b);
                        }
                    };
                } catch (TwitterException e) {
                    Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "RequestFollowers", 308, e.getMessage());
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1692b.clear();
                            Iterator<User> it = AnonymousClass11.this.f1698a.iterator();
                            while (it.hasNext()) {
                                Twitter.this.f1692b.add(it.next().getName());
                            }
                            Twitter.this.FollowersReceived(Twitter.this.f1692b);
                        }
                    };
                }
                handler.post(runnable);
            } catch (Throwable th) {
                Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Twitter.this.f1692b.clear();
                        Iterator<User> it = AnonymousClass11.this.f1698a.iterator();
                        while (it.hasNext()) {
                            Twitter.this.f1692b.add(it.next().getName());
                        }
                        Twitter.this.FollowersReceived(Twitter.this.f1692b);
                    }
                });
                throw th;
            }
        }
    }

    @SimpleEvent(description = "This event is raised when all of the followers of the logged-in user requested through <code>RequestFollowers</code> have been retrieved. A list of the followers can then be found in the <code>followers</code> parameter or the <code>Followers</code> property.")
    public void FollowersReceived(List<String> list) {
        EventDispatcher.dispatchEvent(this, "FollowersReceived", list);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "This property contains a list of the followers of the logged-in user.  Initially, the list is empty.  To set it, the program must: <ol> <li> Call the <code>Authorize</code> method.</li> <li> Wait for the <code>IsAuthorized</code> event.</li> <li> Call the <code>RequestFollowers</code> method.</li> <li> Wait for the <code>FollowersReceived</code> event.</li></ol>\nThe value of this property will then be set to the list of followers (and maintain its value until any subsequent call to <code>RequestFollowers</code>).")
    public List<String> Followers() {
        return this.f1692b;
    }

    @SimpleFunction(description = "Requests the 20 most recent direct messages sent to the logged-in user.  When the messages have been retrieved, the system will raise the <code>DirectMessagesReceived</code> event and set the <code>DirectMessages</code> property to the list of messages.<p><u>Requirements</u>: This should only be called after the <code>IsAuthorized</code> event has been raised, indicating that the user has successfully logged in to Twitter.</p>")
    public void RequestDirectMessages() {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "RequestDirectMessages", 309, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new AnonymousClass12());
        }
    }

    /* renamed from: com.google.appinventor.components.runtime.Twitter$12, reason: invalid class name */
    class AnonymousClass12 implements Runnable {

        /* renamed from: a, reason: collision with other field name */
        List<DirectMessage> f1699a = Collections.emptyList();

        AnonymousClass12() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            Runnable runnable;
            try {
                try {
                    this.f1699a = Twitter.this.f1689a.getDirectMessages();
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1694d.clear();
                            for (DirectMessage directMessage : AnonymousClass12.this.f1699a) {
                                Twitter.this.f1694d.add(directMessage.getSenderScreenName() + " " + directMessage.getText());
                            }
                            Twitter.this.DirectMessagesReceived(Twitter.this.f1694d);
                        }
                    };
                } catch (TwitterException e) {
                    Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "RequestDirectMessages", 309, e.getMessage());
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1694d.clear();
                            for (DirectMessage directMessage : AnonymousClass12.this.f1699a) {
                                Twitter.this.f1694d.add(directMessage.getSenderScreenName() + " " + directMessage.getText());
                            }
                            Twitter.this.DirectMessagesReceived(Twitter.this.f1694d);
                        }
                    };
                }
                handler.post(runnable);
            } catch (Throwable th) {
                Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Twitter.this.f1694d.clear();
                        for (DirectMessage directMessage : AnonymousClass12.this.f1699a) {
                            Twitter.this.f1694d.add(directMessage.getSenderScreenName() + " " + directMessage.getText());
                        }
                        Twitter.this.DirectMessagesReceived(Twitter.this.f1694d);
                    }
                });
                throw th;
            }
        }
    }

    @SimpleEvent(description = "This event is raised when the recent messages requested through <code>RequestDirectMessages</code> have been retrieved. A list of the messages can then be found in the <code>messages</code> parameter or the <code>Messages</code> property.")
    public void DirectMessagesReceived(List<String> list) {
        EventDispatcher.dispatchEvent(this, "DirectMessagesReceived", list);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "This property contains a list of the most recent messages mentioning the logged-in user.  Initially, the list is empty.  To set it, the program must: <ol> <li> Call the <code>Authorize</code> method.</li> <li> Wait for the <code>Authorized</code> event.</li> <li> Call the <code>RequestDirectMessages</code> method.</li> <li> Wait for the <code>DirectMessagesReceived</code> event.</li></ol>\nThe value of this property will then be set to the list of direct messages retrieved (and maintain that value until any subsequent call to <code>RequestDirectMessages</code>).")
    public List<String> DirectMessages() {
        return this.f1694d;
    }

    @SimpleFunction(description = "This sends a direct (private) message to the specified user.  The message will be trimmed if it exceeds 160characters. <p><u>Requirements</u>: This should only be called after the <code>IsAuthorized</code> event has been raised, indicating that the user has successfully logged in to Twitter.</p>")
    public void DirectMessage(final String str, final String str2) {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "DirectMessage", 310, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.13
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Twitter.this.f1689a.sendDirectMessage(str, str2);
                    } catch (TwitterException e2) {
                        Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "DirectMessage", 310, e2.getMessage());
                    }
                }
            });
        }
    }

    @SimpleFunction
    public void Follow(final String str) {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "Follow", 311, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Twitter.this.f1689a.createFriendship(str);
                    } catch (TwitterException e2) {
                        Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "Follow", 311, e2.getMessage());
                    }
                }
            });
        }
    }

    @SimpleFunction
    public void StopFollowing(final String str) {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "StopFollowing", 312, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Twitter.this.f1689a.destroyFriendship(str);
                    } catch (TwitterException e2) {
                        Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "StopFollowing", 312, e2.getMessage());
                    }
                }
            });
        }
    }

    @SimpleFunction
    public void RequestFriendTimeline() {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "RequestFriendTimeline", 313, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new AnonymousClass4());
        }
    }

    /* renamed from: com.google.appinventor.components.runtime.Twitter$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {

        /* renamed from: a, reason: collision with other field name */
        List<Status> f1703a = Collections.emptyList();

        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            Runnable runnable;
            try {
                try {
                    this.f1703a = Twitter.this.f1689a.getHomeTimeline();
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1693c.clear();
                            for (Status status : AnonymousClass4.this.f1703a) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(status.getUser().getScreenName());
                                arrayList.add(status.getText());
                                Twitter.this.f1693c.add(arrayList);
                            }
                            Twitter.this.FriendTimelineReceived(Twitter.this.f1693c);
                        }
                    };
                } catch (TwitterException e) {
                    Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "RequestFriendTimeline", 313, e.getMessage());
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1693c.clear();
                            for (Status status : AnonymousClass4.this.f1703a) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(status.getUser().getScreenName());
                                arrayList.add(status.getText());
                                Twitter.this.f1693c.add(arrayList);
                            }
                            Twitter.this.FriendTimelineReceived(Twitter.this.f1693c);
                        }
                    };
                }
                handler.post(runnable);
            } catch (Throwable th) {
                Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Twitter.this.f1693c.clear();
                        for (Status status : AnonymousClass4.this.f1703a) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(status.getUser().getScreenName());
                            arrayList.add(status.getText());
                            Twitter.this.f1693c.add(arrayList);
                        }
                        Twitter.this.FriendTimelineReceived(Twitter.this.f1693c);
                    }
                });
                throw th;
            }
        }
    }

    @SimpleEvent(description = "This event is raised when the messages requested through <code>RequestFriendTimeline</code> have been retrieved. The <code>timeline</code> parameter and the <code>Timeline</code> property will contain a list of lists, where each sub-list contains a status update of the form (username message)")
    public void FriendTimelineReceived(List<List<String>> list) {
        EventDispatcher.dispatchEvent(this, "FriendTimelineReceived", list);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "This property contains the 20 most recent messages of users being followed.  Initially, the list is empty.  To set it, the program must: <ol> <li> Call the <code>Authorize</code> method.</li> <li> Wait for the <code>IsAuthorized</code> event.</li> <li> Specify users to follow with one or more calls to the <code>Follow</code> method.</li> <li> Call the <code>RequestFriendTimeline</code> method.</li> <li> Wait for the <code>FriendTimelineReceived</code> event.</li> </ol>\nThe value of this property will then be set to the list of messages (and maintain its value until any subsequent call to <code>RequestFriendTimeline</code>.")
    public List<List<String>> FriendTimeline() {
        return this.f1693c;
    }

    @SimpleFunction(description = "This searches Twitter for the given String query.<p><u>Requirements</u>: This should only be called after the <code>IsAuthorized</code> event has been raised, indicating that the user has successfully logged in to Twitter.</p>")
    public void SearchTwitter(String str) {
        if (this.f1689a == null || this.j.length() == 0) {
            this.form.dispatchErrorOccurredEvent(this, "SearchTwitter", 314, "Need to login?");
        } else {
            AsynchUtil.runAsynchronously(new AnonymousClass5(str));
        }
    }

    /* renamed from: com.google.appinventor.components.runtime.Twitter$5, reason: invalid class name */
    class AnonymousClass5 implements Runnable {

        /* renamed from: a, reason: collision with other field name */
        final /* synthetic */ String f1704a;

        /* renamed from: a, reason: collision with other field name */
        List<Status> f1705a = Collections.emptyList();

        AnonymousClass5(String str) {
            this.f1704a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            Runnable runnable;
            try {
                try {
                    this.f1705a = Twitter.this.f1689a.search(new Query(this.f1704a)).getTweets();
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1695e.clear();
                            for (Status status : AnonymousClass5.this.f1705a) {
                                Twitter.this.f1695e.add(status.getUser().getName() + " " + status.getText());
                            }
                            Twitter.this.SearchSuccessful(Twitter.this.f1695e);
                        }
                    };
                } catch (TwitterException e) {
                    Twitter.this.form.dispatchErrorOccurredEvent(Twitter.this, "SearchTwitter", 314, e.getMessage());
                    handler = Twitter.this.f1686a;
                    runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Twitter.this.f1695e.clear();
                            for (Status status : AnonymousClass5.this.f1705a) {
                                Twitter.this.f1695e.add(status.getUser().getName() + " " + status.getText());
                            }
                            Twitter.this.SearchSuccessful(Twitter.this.f1695e);
                        }
                    };
                }
                handler.post(runnable);
            } catch (Throwable th) {
                Twitter.this.f1686a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Twitter.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Twitter.this.f1695e.clear();
                        for (Status status : AnonymousClass5.this.f1705a) {
                            Twitter.this.f1695e.add(status.getUser().getName() + " " + status.getText());
                        }
                        Twitter.this.SearchSuccessful(Twitter.this.f1695e);
                    }
                });
                throw th;
            }
        }
    }

    @SimpleEvent(description = "This event is raised when the results of the search requested through <code>SearchSuccessful</code> have been retrieved. A list of the results can then be found in the <code>results</code> parameter or the <code>Results</code> property.")
    public void SearchSuccessful(List<String> list) {
        EventDispatcher.dispatchEvent(this, "SearchSuccessful", list);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "This property, which is initially empty, is set to a list of search results after the program: <ol><li>Calls the <code>SearchTwitter</code> method.</li> <li>Waits for the <code>SearchSuccessful</code> event.</li></ol>\nThe value of the property will then be the same as the parameter to <code>SearchSuccessful</code>.  Note that it is not necessary to call the <code>Authorize</code> method before calling <code>SearchTwitter</code>.")
    public List<String> SearchResults() {
        return this.f1695e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, String str2) {
        AccessToken accessTokenM218a = m218a();
        this.f1690a = accessTokenM218a;
        if (accessTokenM218a == null) {
            return false;
        }
        if (this.f1689a == null) {
            this.f1689a = new TwitterFactory().getInstance();
        }
        try {
            this.f1689a.setOAuthConsumer(this.g, this.h);
            this.f1689a.setOAuthAccessToken(this.f1690a);
        } catch (IllegalStateException unused) {
        }
        if (this.j.trim().length() != 0) {
            return true;
        }
        try {
            this.j = this.f1689a.verifyCredentials().getScreenName();
            return true;
        } catch (TwitterException unused2) {
            m221a();
            return false;
        }
    }
}
