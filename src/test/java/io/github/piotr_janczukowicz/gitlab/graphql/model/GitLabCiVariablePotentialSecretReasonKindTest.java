package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiVariablePotentialSecretReasonKindTest
        extends AbstractOpenStringEnumTest<GitLabCiVariablePotentialSecretReasonKind> {

    GitLabCiVariablePotentialSecretReasonKindTest() {
        super(
                GitLabCiVariablePotentialSecretReasonKind.class,
                GitLabCiVariablePotentialSecretReasonKind::of,
                GitLabCiVariablePotentialSecretReasonKind::value,
                "unknown-value",
                GitLabCiVariablePotentialSecretReasonKind.UNRECOGNIZED);
    }
}
