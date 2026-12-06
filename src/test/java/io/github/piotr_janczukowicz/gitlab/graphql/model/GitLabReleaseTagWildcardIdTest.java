package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabReleaseTagWildcardIdTest extends AbstractClosedStringEnumTest<GitLabReleaseTagWildcardId> {

    GitLabReleaseTagWildcardIdTest() {
        super(
                GitLabReleaseTagWildcardId.class,
                GitLabReleaseTagWildcardId::of,
                GitLabReleaseTagWildcardId::value,
                "unknown-value");
    }
}
