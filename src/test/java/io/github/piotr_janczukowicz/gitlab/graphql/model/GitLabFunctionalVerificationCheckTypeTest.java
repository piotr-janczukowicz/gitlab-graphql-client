package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabFunctionalVerificationCheckTypeTest
        extends AbstractClosedStringEnumTest<GitLabFunctionalVerificationCheckType> {

    GitLabFunctionalVerificationCheckTypeTest() {
        super(
                GitLabFunctionalVerificationCheckType.class,
                GitLabFunctionalVerificationCheckType::of,
                GitLabFunctionalVerificationCheckType::value,
                "unknown-value");
    }
}
