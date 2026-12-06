package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityUpdateTrackedContextQuotaInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitLabSecurityUpdateTrackedContextQuotaInputBuilder builder =
                GitLabSecurityUpdateTrackedContextQuotaInputBuilder.builder(
                                ModelCatalogFixtures.securityUpdateTrackedContextQuotaInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenQuotaIsNull() {
        final GitLabSecurityUpdateTrackedContextQuotaInputBuilder builder =
                GitLabSecurityUpdateTrackedContextQuotaInputBuilder.builder(
                                ModelCatalogFixtures.securityUpdateTrackedContextQuotaInput())
                        .quota(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("quota");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityUpdateTrackedContextQuotaInput input =
                GitLabSecurityUpdateTrackedContextQuotaInputBuilder.builder()
                        .organizationId("x")
                        .quota(1)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"), entry("quota", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityUpdateTrackedContextQuotaInput input =
                GitLabSecurityUpdateTrackedContextQuotaInputBuilder.builder()
                        .clientMutationId("x")
                        .organizationId("x")
                        .quota(1)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("organizationId", "x"), entry("quota", 1));
    }
}
