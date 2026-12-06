package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCustomerRelationsOrganizationStateTest
        extends AbstractClosedStringEnumTest<GitLabCustomerRelationsOrganizationState> {

    GitLabCustomerRelationsOrganizationStateTest() {
        super(
                GitLabCustomerRelationsOrganizationState.class,
                GitLabCustomerRelationsOrganizationState::of,
                GitLabCustomerRelationsOrganizationState::value,
                "unknown-value");
    }
}
