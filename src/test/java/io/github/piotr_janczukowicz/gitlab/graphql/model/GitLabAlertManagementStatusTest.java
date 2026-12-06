package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAlertManagementStatusTest extends AbstractOpenStringEnumTest<GitLabAlertManagementStatus> {

    GitLabAlertManagementStatusTest() {
        super(
                GitLabAlertManagementStatus.class,
                GitLabAlertManagementStatus::of,
                GitLabAlertManagementStatus::value,
                "unknown-value",
                GitLabAlertManagementStatus.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabAlertManagementStatus.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
