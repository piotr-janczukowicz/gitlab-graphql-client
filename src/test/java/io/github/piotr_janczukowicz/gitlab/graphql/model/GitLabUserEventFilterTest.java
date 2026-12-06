package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserEventFilterTest extends AbstractClosedStringEnumTest<GitLabUserEventFilter> {

    GitLabUserEventFilterTest() {
        super(GitLabUserEventFilter.class, GitLabUserEventFilter::of, GitLabUserEventFilter::value, "unknown-value");
    }
}
