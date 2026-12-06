package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPagesDeploymentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"active\":true" + "," + "\"ciBuildId\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"deletedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"expiresAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"fileCount\":1" + "," + "\"id\":\"x\"" + "," + "\"pathPrefix\":\"x\"" + ","
                    + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"rootDirectory\":\"x\"" + ","
                    + "\"size\":\"1\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPagesDeploymentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.ciBuildId());
        values.add(selector.createdAt());
        values.add(selector.deletedAt());
        values.add(selector.expiresAt());
        values.add(selector.fileCount());
        values.add(selector.id());
        values.add(selector.pathPrefix());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.rootDirectory());
        values.add(selector.size());
        values.add(selector.updatedAt());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPagesDeploymentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPagesDeploymentSelectorImpl::new,
                GitLabPagesDeploymentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        1.5,
                        "x",
                        BigInteger.ONE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
