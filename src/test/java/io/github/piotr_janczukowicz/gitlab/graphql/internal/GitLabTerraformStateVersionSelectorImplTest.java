package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTerraformStateVersionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdByUser\":{\"active\": true}" + ","
                    + "\"downloadPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"job\":{\"active\": true}" + ","
                    + "\"serial\":1" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabTerraformStateVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.createdByUser(GitLabUserCoreSelector::active));
        values.add(selector.downloadPath());
        values.add(selector.id());
        values.add(selector.job(GitLabCiJobSelector::active));
        values.add(selector.serial());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTerraformStateVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTerraformStateVersionSelectorImpl::new,
                GitLabTerraformStateVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        true,
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
