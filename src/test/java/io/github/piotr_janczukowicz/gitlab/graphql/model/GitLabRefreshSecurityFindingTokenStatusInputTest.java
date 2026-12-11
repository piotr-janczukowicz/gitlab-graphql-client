package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRefreshSecurityFindingTokenStatusInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSecurityFindingUuidIsNull() {
        final GitLabRefreshSecurityFindingTokenStatusInputBuilder builder =
                GitLabRefreshSecurityFindingTokenStatusInputBuilder.builder(
                                ModelCatalogFixtures.refreshSecurityFindingTokenStatusInput())
                        .securityFindingUuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("securityFindingUuid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRefreshSecurityFindingTokenStatusInput input =
                GitLabRefreshSecurityFindingTokenStatusInputBuilder.builder()
                        .securityFindingUuid("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("securityFindingUuid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRefreshSecurityFindingTokenStatusInput input =
                GitLabRefreshSecurityFindingTokenStatusInputBuilder.builder()
                        .clientMutationId("x")
                        .securityFindingUuid("x")
                        .projectPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("securityFindingUuid", "x"), entry("projectPath", "x"));
    }
}
