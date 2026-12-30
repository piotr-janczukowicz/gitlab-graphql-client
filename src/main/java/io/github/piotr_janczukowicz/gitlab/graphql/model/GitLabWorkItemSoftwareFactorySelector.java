package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWorkItemSoftwareFactorySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean canSend();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean inFactory();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> stages();
}
