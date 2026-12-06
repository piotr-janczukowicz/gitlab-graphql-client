package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVerificationStatusFilterInputTest {

    @Test
    void constructor_shouldRefuseNull_whenVerificationStatusIsNull() {
        final GitLabVerificationStatusFilterInputBuilder builder = GitLabVerificationStatusFilterInputBuilder.builder(
                        ModelCatalogFixtures.verificationStatusFilterInput())
                .verificationStatus(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("verificationStatus");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabVerificationStatusFilterInput input = GitLabVerificationStatusFilterInputBuilder.builder()
                .verificationStatus(GitLabRequirementStatusFilter.MISSING)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("verificationStatus", "MISSING"));
    }
}
