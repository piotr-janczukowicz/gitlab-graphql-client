package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationUserAccessLevelTest extends AbstractOpenStringEnumTest<GitLabOrganizationUserAccessLevel> {

    GitLabOrganizationUserAccessLevelTest() {
        super(
                GitLabOrganizationUserAccessLevel.class,
                GitLabOrganizationUserAccessLevel::of,
                GitLabOrganizationUserAccessLevel::value,
                "unknown-value",
                GitLabOrganizationUserAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabOrganizationUserAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
