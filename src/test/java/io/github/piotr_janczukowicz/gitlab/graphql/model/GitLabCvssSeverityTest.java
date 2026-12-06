package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCvssSeverityTest extends AbstractOpenStringEnumTest<GitLabCvssSeverity> {

    GitLabCvssSeverityTest() {
        super(
                GitLabCvssSeverity.class,
                GitLabCvssSeverity::of,
                GitLabCvssSeverity::value,
                "unknown-value",
                GitLabCvssSeverity.UNRECOGNIZED);
    }
}
