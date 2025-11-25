package com.sex.comment.base.activity;


import android.os.Bundle;
import android.p000os.util.C0257dk;
import android.p000os.util.C0319ek;
import android.p000os.util.C1086xf;
import android.p000os.util.DialogC0071ak;
import android.p000os.util.xk0;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewbinding.ViewBinding;


import com.sex.comment.R;
//import com.sex.comment.layout;
//import com.sex.comment.style;
//import com.sex.comment.base.activity.BaseActivity;
import com.sex.comment.base.viewmodel.BaseViewModel;

/* loaded from: classes.dex */
public abstract class BaseActivity<VM extends BaseViewModel, VB extends ViewBinding> extends AppCompatActivity {

    /* renamed from: a */
    public DialogC0071ak f6207a;

    /* renamed from: b */
    public VB f6208b;

    /* renamed from: c */
    public VM f6209c;

    /* renamed from: b */
    public static final void m4534b(BaseActivity baseActivity, String str) {
        xk0.m5617h(baseActivity, "this$0");
        xk0.m5619f(str, "it");
        baseActivity.m4526n(str);
    }

    /* renamed from: c */
    public static final void m4533c(BaseActivity baseActivity, Boolean bool) {
        xk0.m5617h(baseActivity, "this$0");
        baseActivity.m4530g();
    }

    /* renamed from: d */
    public final void m4532d() {
        m4528j().m4513b().m4511c().observe(this, new Observer() { // from class: android.os.util.vj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseActivity.m4534b(BaseActivity.this, (String) obj);
            }
        });
        m4528j().m4513b().m4512b().observe(this, new Observer() { // from class: android.os.util.wj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseActivity.m4533c(BaseActivity.this, (Boolean) obj);
            }
        });
    }

    /* renamed from: e */
    public abstract void mo1117e();

    /* renamed from: f */
    public final VM m4531f() {
        ViewModel viewModel = new ViewModelProvider(this).get((Class) C0319ek.m8840a(this));
        xk0.m5619f(viewModel, "ViewModelProvider(this).get(getVmClazz(this))");
        return (VM) viewModel;
    }

    /* renamed from: g */
    public final void m4530g() {
        DialogC0071ak dialogC0071ak = this.f6207a;
        if (dialogC0071ak == null) {
            return;
        }
        dialogC0071ak.dismiss();
    }

    /* renamed from: h */
    public final VB m4529h() {
        VB vb = this.f6208b;
        if (vb != null) {
            return vb;
        }
        xk0.m5604u("_binding");
        throw null;
    }

    /* renamed from: i */
    public abstract void mo1116i();

    /* renamed from: j */
    public final VM m4528j() {
        VM vm = this.f6209c;
        if (vm != null) {
            return vm;
        }
        xk0.m5604u("mViewModel");
        throw null;
    }

    /* renamed from: k */
    public abstract void mo1115k();

    /* renamed from: l */
    public abstract void mo1114l(Bundle bundle);

    /* renamed from: m */
    public final void m4527m(VM vm) {
        xk0.m5617h(vm, "<set-?>");
        this.f6209c = vm;
    }

    /* renamed from: n */
    public final void m4526n(String str) {
        xk0.m5617h(str, "tip");
        DialogC0071ak.OooO00o oooO00o = new DialogC0071ak.OooO00o(this, R.style.dialogTransparent);
        oooO00o.m9834h(R$layout.loading_progressbar_layout);
        oooO00o.m9837e();
        oooO00o.m9833i(R$id.tip, str);
        oooO00o.m9836f(false);
        this.f6207a = oooO00o.m9832j();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        xk0.m5619f(layoutInflater, "layoutInflater");
        VB vb = (VB) C0257dk.m9072c(this, layoutInflater);
        this.f6208b = vb;
        if (vb != null) {
            setContentView(vb.getRoot());
            C1086xf m5650n = C1086xf.m5650n(this);
            m5650n.m5646s(0);
            m5650n.m5687V();
            m4527m(m4531f());
            mo1114l(bundle);
            mo1116i();
            mo1117e();
            m4532d();
            mo1115k();
            return;
        }
        xk0.m5604u("_binding");
        throw null;
    }
}

