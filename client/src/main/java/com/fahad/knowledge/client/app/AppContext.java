package com.fahad.knowledge.client.app;

import com.fahad.knowledge.client.domain.port.*;
import com.fahad.knowledge.client.infrastructure.http.*;
import com.fahad.knowledge.client.util.ClientConfig;
import com.fahad.knowledge.client.util.TokenStore;

/**
 * DI-lite container. Wires ports to REST adapters once at startup.
 * Controllers depend on port interfaces only — implementation swap (e.g. mock for tests) is one line.
 */
public final class AppContext {

    private final TokenStore tokens;
    private final ClientConfig config;
    private final RestClient http;
    private final AuthApi authApi;
    private final BookApi bookApi;
    private final CategoryApi categoryApi;
    private final MemberApi memberApi;
    private final LoanApi loanApi;
    private final ReportApi reportApi;

    private static AppContext INSTANCE;

    private AppContext() {
        this.tokens = new TokenStore();
        this.config = ClientConfig.defaults();
        this.http = new RestClient(config, tokens);
        this.authApi = new RestAuthApi(http);
        this.bookApi = new RestBookApi(http);
        this.categoryApi = new RestCategoryApi(http);
        this.memberApi = new RestMemberApi(http);
        this.loanApi = new RestLoanApi(http);
        this.reportApi = new RestReportApi(http);
    }

    public static AppContext get() {
        if (INSTANCE == null) INSTANCE = new AppContext();
        return INSTANCE;
    }

    public TokenStore tokens() { return tokens; }
    public AuthApi auth() { return authApi; }
    public BookApi books() { return bookApi; }
    public CategoryApi categories() { return categoryApi; }
    public MemberApi members() { return memberApi; }
    public LoanApi loans() { return loanApi; }
    public ReportApi reports() { return reportApi; }
}
