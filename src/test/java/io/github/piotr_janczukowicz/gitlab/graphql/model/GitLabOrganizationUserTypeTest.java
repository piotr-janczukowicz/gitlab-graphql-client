package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationUserTypeTest extends AbstractClosedStringEnumTest<GitLabOrganizationUserType> {

    GitLabOrganizationUserTypeTest() {
        super(
                GitLabOrganizationUserType.class,
                GitLabOrganizationUserType::of,
                GitLabOrganizationUserType::value,
                "unknown-value");
    }
}
