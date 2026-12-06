package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateTerraformStateProtectionRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateTerraformStateProtectionRuleInputBuilder builder =
                GitLabUpdateTerraformStateProtectionRuleInputBuilder.builder(
                                ModelCatalogFixtures.updateTerraformStateProtectionRuleInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateTerraformStateProtectionRuleInput input =
                GitLabUpdateTerraformStateProtectionRuleInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateTerraformStateProtectionRuleInput input =
                GitLabUpdateTerraformStateProtectionRuleInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .stateName("x")
                        .minimumAccessLevelForWrite(GitLabTerraformStateProtectionRuleAccessLevel.DEVELOPER)
                        .allowedFrom(GitLabTerraformStateProtectionRuleAllowedFrom.ANYWHERE)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("stateName", "x"),
                        entry("minimumAccessLevelForWrite", "DEVELOPER"),
                        entry("allowedFrom", "ANYWHERE"));
    }
}
